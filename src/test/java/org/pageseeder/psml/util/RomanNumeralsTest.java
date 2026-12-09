package org.pageseeder.psml.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

final class RomanNumeralsTest {

  @Test
  void testToUpperRoman() {
    assertEquals("I", RomanNumerals.toUpperRoman(1));
    assertEquals("IV", RomanNumerals.toUpperRoman(4));
    assertEquals("IX", RomanNumerals.toUpperRoman(9));
    assertEquals("XIV", RomanNumerals.toUpperRoman(14));
    assertEquals("XL", RomanNumerals.toUpperRoman(40));
    assertEquals("XC", RomanNumerals.toUpperRoman(90));
    assertEquals("CDXLIV", RomanNumerals.toUpperRoman(444));
    assertEquals("MCMXCIV", RomanNumerals.toUpperRoman(1994));
    assertEquals("MMMCMXCIX", RomanNumerals.toUpperRoman(3999));
  }

  @Test
  void testToLowerRoman() {
    assertEquals("i", RomanNumerals.toLowerRoman(1));
    assertEquals("xxviii", RomanNumerals.toLowerRoman(28));
    assertEquals("mcmxciv", RomanNumerals.toLowerRoman(1994));
  }

  @Test
  void testOutOfRange() {
    assertEquals("0", RomanNumerals.toUpperRoman(0));
    assertEquals("-1", RomanNumerals.toLowerRoman(-1));
    assertEquals("4000", RomanNumerals.toUpperRoman(4000));
  }

}
