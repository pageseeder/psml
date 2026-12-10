plugins {
  id("java-library")
  id("maven-publish")
  jacoco
  alias(libs.plugins.cyclonedx)
  alias(libs.plugins.jreleaser)
  alias(libs.plugins.sonar)
  alias(libs.plugins.versions)
}

val title: String by project
val gitName: String by project
val website: String by project

group = "org.pageseeder.psml"
version = file("version.txt").readText().trim()
description = findProperty("description") as String?

repositories {
  mavenCentral()
}

java {
  sourceCompatibility = JavaVersion.VERSION_11
  targetCompatibility = JavaVersion.VERSION_11
  toolchain {
    languageVersion.set(JavaLanguageVersion.of(11))
  }
  withJavadocJar()
  withSourcesJar()
}

dependencies {
  api(libs.slf4j.api)
  api(libs.pso.xmlwriter)
  api(libs.pso.diffx)
  api(libs.jspecify)

  testImplementation(platform(libs.junit.bom))
  testImplementation(libs.bundles.junit)
  testImplementation(libs.hamcrest)
  testImplementation(libs.xmlunit.core)
  testImplementation(libs.xmlunit.matchers)
  testImplementation(libs.commons.io)
  testImplementation(libs.jspecify)

  testRuntimeOnly(libs.junit.jupiter.engine)
  testRuntimeOnly(libs.slf4j.simple)
  testRuntimeOnly (libs.saxon.he)
  testRuntimeOnly(libs.rhino.engine) {
    because("Required by TeX/AsciiMath conversion in Java 15+")
  }
}

sonar {
  properties {
    property("sonar.projectKey", "pageseeder_psml")
    property("sonar.organization", "pageseeder")
    // Tell SonarCloud where the JaCoCo XML report is
    property(
      "sonar.coverage.jacoco.xmlReportPaths",
      layout.buildDirectory.file("reports/jacoco/test/jacocoTestReport.xml").get().asFile.absolutePath
    )
  }
}

tasks.wrapper {
  gradleVersion = "8.14.8"
  distributionType = Wrapper.DistributionType.BIN
}

tasks.cyclonedxBom {
  includeConfigs = listOf("runtimeClasspath")
}

tasks.assemble {
  dependsOn(tasks.cyclonedxBom)
}

tasks.test {
  useJUnitPlatform()
  // Rhino's bytecode compiler (BodyCodegen) recurses deeply when compiling the KaTeX bundle.
  // The default 512 KB thread stack is enough on macOS but too small on Linux CI runners.
  jvmArgs("-Xss4m")
  finalizedBy(tasks.jacocoTestReport)
}

tasks.jacocoTestReport {
  dependsOn(tasks.test)
  reports {
    xml.required.set(true)   // Sonar reads this
    html.required.set(true)  // nice to have for CI artifacts/debugging
    csv.required.set(false)
  }
}

tasks.jar {
  manifest {
    attributes(
      "Automatic-Module-Name" to "org.pageseeder.psml",
      "Build-Jdk-Spec" to java.toolchain.languageVersion.get().toString(),
      "Bundle-License" to "https://www.apache.org/licenses/LICENSE-2.0.txt",
      "Implementation-Title" to title,
      "Implementation-Vendor" to "Allette Systems",
      "Implementation-Version" to project.version.toString()
    )
  }
}

tasks.withType<Javadoc> {
  options {
    encoding = "UTF-8"
  }
}

publishing {
  publications {
    create<MavenPublication>("maven") {
      from(components["java"])
      artifact(layout.buildDirectory.file("reports/bom.json")) {
        classifier = "cyclonedx"
        extension = "json"
        builtBy(tasks.cyclonedxBom)
      }
      pom {
        name.set(title)
        description.set(project.description)
        url.set(website)
        licenses {
          license {
            name.set("The Apache Software License, Version 2.0")
            url.set("https://www.apache.org/licenses/LICENSE-2.0.txt")
          }
        }
        organization {
          name.set("Allette Systems")
          url.set("https://www.allette.com.au")
        }
        scm {
          url.set("https://github.com/pageseeder/${gitName}.git")
          connection.set("scm:git:https://github.com/pageseeder/${gitName}.git")
          developerConnection.set("scm:git:ssh://git@github.com/pageseeder/${gitName}.git")
        }
        developers {
          developer {
            name.set("Alberto Santos")
            email.set("asantos@allette.com.au")
          }
          developer {
            name.set("Christophe Lauret")
            email.set("clauret@weborganic.com")
          }
          developer {
            name.set("Jean-Baptiste Reure")
            email.set("jbreure@weborganic.com")
          }
          developer {
            name.set("Philip Rutherford")
            email.set("philipr@weborganic.com")
          }
        }
      }
    }
  }
  repositories {
    maven {
      url = layout.buildDirectory.dir("staging-deploy").get().asFile.toURI()
    }
  }
}

// Maven Central only requires MD5 and SHA-1 checksums; keep SHA-512 and drop the redundant
// SHA-256 files to reduce the number of files in the deployment bundle.
tasks.withType<PublishToMavenRepository>().configureEach {
  val stagingDir = layout.buildDirectory.dir("staging-deploy")
  doLast {
    stagingDir.get().asFileTree.matching { include("**/*.sha256") }.forEach { it.delete() }
  }
}

jreleaser {
  configFile.set(file("jreleaser.toml"))
}
