package org.pageseeder.psml.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

final class NumeralsTest {

  @Test
  void testToLowerAlpha() {
    assertEquals("a", Numerals.toLowerAlpha(1));
    assertEquals("z", Numerals.toLowerAlpha(26));
    assertEquals("aa", Numerals.toLowerAlpha(27));
    assertEquals("ab", Numerals.toLowerAlpha(28));
    assertEquals("az", Numerals.toLowerAlpha(52));
    assertEquals("ba", Numerals.toLowerAlpha(53));
    assertEquals("zz", Numerals.toLowerAlpha(702));
    assertEquals("aaa", Numerals.toLowerAlpha(703));
  }

  @Test
  void testToUpperAlpha() {
    assertEquals("A", Numerals.toUpperAlpha(1));
    assertEquals("Z", Numerals.toUpperAlpha(26));
    assertEquals("AA", Numerals.toUpperAlpha(27));
    assertEquals("AB", Numerals.toUpperAlpha(28));
    assertEquals("AAA", Numerals.toUpperAlpha(703));
  }

  @Test
  void testToUpperRoman() {
    assertEquals("I", Numerals.toUpperRoman(1));
    assertEquals("IV", Numerals.toUpperRoman(4));
    assertEquals("IX", Numerals.toUpperRoman(9));
    assertEquals("XIV", Numerals.toUpperRoman(14));
    assertEquals("XL", Numerals.toUpperRoman(40));
    assertEquals("XC", Numerals.toUpperRoman(90));
    assertEquals("CDXLIV", Numerals.toUpperRoman(444));
    assertEquals("MCMXCIV", Numerals.toUpperRoman(1994));
    assertEquals("MMMCMXCIX", Numerals.toUpperRoman(3999));
  }

  @Test
  void testToLowerRoman() {
    assertEquals("i", Numerals.toLowerRoman(1));
    assertEquals("xxviii", Numerals.toLowerRoman(28));
    assertEquals("mcmxciv", Numerals.toLowerRoman(1994));
  }

  @Test
  void testOutOfRange() {
    assertEquals("0", Numerals.toLowerAlpha(0));
    assertEquals("-1", Numerals.toUpperAlpha(-1));
    assertEquals("0", Numerals.toUpperRoman(0));
    assertEquals("-1", Numerals.toLowerRoman(-1));
    assertEquals("4000", Numerals.toUpperRoman(4000));
  }

}
