package org.pageseeder.psml.util;

import java.util.Locale;

/**
 * Utility class to convert numbers to Roman numerals.
 *
 * <p>Only values from 1 to 3999 can be represented with standard Roman numerals,
 * values outside this range are returned as decimal numbers.
 *
 * <p>This class is not instantiable and is designed for static access only.
 *
 * @author Christophe Lauret
 *
 * @version 1.8.7
 * @since 1.8.7
 */
public final class RomanNumerals {

  /** Roman numeral values, in descending order */
  private static final int[] VALUES = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};

  /** Uppercase Roman numeral symbols matching {@link #VALUES} */
  private static final String[] SYMBOLS = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};

  private RomanNumerals() {
  }

  /**
   * Returns the uppercase Roman numeral for the specified value.
   *
   * @param value the number to convert
   *
   * @return the uppercase Roman numeral or the decimal value if outside the range 1-3999
   */
  public static String toUpperRoman(int value) {
    if (value <= 0 || value >= 4000) return String.valueOf(value);
    StringBuilder number = new StringBuilder();
    int remaining = value;
    for (int i = 0; i < VALUES.length; i++) {
      while (remaining >= VALUES[i]) {
        number.append(SYMBOLS[i]);
        remaining -= VALUES[i];
      }
    }
    return number.toString();
  }

  /**
   * Returns the lowercase Roman numeral for the specified value.
   *
   * @param value the number to convert
   *
   * @return the lowercase Roman numeral or the decimal value if outside the range 1-3999
   */
  public static String toLowerRoman(int value) {
    return toUpperRoman(value).toLowerCase(Locale.ROOT);
  }

}
