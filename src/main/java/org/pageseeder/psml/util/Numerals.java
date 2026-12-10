package org.pageseeder.psml.util;

import java.util.Locale;

/**
 * Utility class to convert numbers to alphabetic and Roman numerals.
 *
 * <p>Alphabetic numerals follow the same sequence as spreadsheet columns:
 * a, b, ..., z, aa, ab, ..., az, ba, ..., zz, aaa, ...
 *
 * <p>Only values from 1 to 3999 can be represented with standard Roman numerals.
 *
 * <p>Values that cannot be represented are returned as decimal numbers.
 *
 * <p>This class is not instantiable and is designed for static access only.
 *
 * @author Christophe Lauret
 *
 * @version 1.8.7
 * @since 1.8.7
 */
public final class Numerals {

  /** Number of letters in the alphabet */
  private static final int ALPHABET_SIZE = 26;

  /** Roman numeral values, in descending order */
  private static final int[] ROMAN_VALUES = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};

  /** Uppercase Roman numeral symbols matching {@link #ROMAN_VALUES} */
  private static final String[] ROMAN_SYMBOLS = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};

  private Numerals() {
  }

  /**
   * Returns the lowercase alphabetic numeral for the specified value.
   *
   * @param value the number to convert
   *
   * @return the lowercase alphabetic numeral or the decimal value if not positive
   */
  public static String toLowerAlpha(int value) {
    return toAlpha(value, 'a');
  }

  /**
   * Returns the uppercase alphabetic numeral for the specified value.
   *
   * @param value the number to convert
   *
   * @return the uppercase alphabetic numeral or the decimal value if not positive
   */
  public static String toUpperAlpha(int value) {
    return toAlpha(value, 'A');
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
    for (int i = 0; i < ROMAN_VALUES.length; i++) {
      while (remaining >= ROMAN_VALUES[i]) {
        number.append(ROMAN_SYMBOLS[i]);
        remaining -= ROMAN_VALUES[i];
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

  private static String toAlpha(int value, char first) {
    if (value <= 0) return String.valueOf(value);
    StringBuilder number = new StringBuilder();
    int remaining = value;
    while (remaining > 0) {
      remaining--;
      number.insert(0, (char) (first + remaining % ALPHABET_SIZE));
      remaining /= ALPHABET_SIZE;
    }
    return number.toString();
  }

}
