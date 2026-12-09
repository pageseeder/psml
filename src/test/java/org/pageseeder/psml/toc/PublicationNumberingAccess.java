package org.pageseeder.psml.toc;

/**
 * Test helper exposing the protected numbering method of {@link PublicationNumbering}.
 */
public final class PublicationNumberingAccess {

  private PublicationNumberingAccess() {}

  public static String loweralpha(int value) {
    return PublicationNumbering.numbering(value, PublicationNumbering.NumberType.LOWERALPHA);
  }

  public static String upperalpha(int value) {
    return PublicationNumbering.numbering(value, PublicationNumbering.NumberType.UPPERALPHA);
  }
}
