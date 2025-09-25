package com.example.shortener.util;

public final class Base62 {
  private static final char[] ALPHABET = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();

  private Base62() {}

  public static String encode(long num) {
    if (num == 0) return "0";
    StringBuilder sb = new StringBuilder();
    while (num > 0) {
      int idx = (int)(num % 62);
      sb.append(ALPHABET[idx]);
      num /= 62;
    }
    return sb.reverse().toString();
  }
}
