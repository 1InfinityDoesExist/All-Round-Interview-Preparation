package com.codivora.education.dsainterview.hashing;

/** Chapter 5, Part 3, Problem 14: Longest Palindromic Substring. */
public class LongestPalindromicSubstring {

  public static String longestPalindromeBrute(String s) {
    int maxLen = 0;
    String result = "";
    for (int i = 0; i < s.length(); i++) {
      for (int j = i; j < s.length(); j++) {
        String sub = s.substring(i, j + 1);
        if (isPalindrome(sub) && sub.length() > maxLen) {
          result = sub;
          maxLen = sub.length();
        }
      }
    }
    return result;
  }

  private static boolean isPalindrome(String str) {
    int l = 0, r = str.length() - 1;
    while (l < r) {
      if (str.charAt(l++) != str.charAt(r--)) return false;
    }
    return true;
  }

  public static String longestPalindrome(String s) {
    if (s == null || s.length() < 1) return "";
    int start = 0, end = 0;

    for (int i = 0; i < s.length(); i++) {
      int len1 = expand(s, i, i); // odd length, center at i
      int len2 = expand(s, i, i + 1); // even length, center between i and i+1
      int len = Math.max(len1, len2);
      if (len > end - start) {
        start = i - (len - 1) / 2;
        end = i + len / 2;
      }
    }
    return s.substring(start, end + 1);
  }

  private static int expand(String s, int left, int right) {
    while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
      left--;
      right++;
    }
    return right - left - 1;
  }
}
