package com.codivora.education.dsainterview.hashing;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class LongestPalindromicSubstringTest {

  @Test
  void bruteForceFindsLongestPalindrome() {
    assertThat(LongestPalindromicSubstring.longestPalindromeBrute("cbbd")).isEqualTo("bb");
  }

  @Test
  void expandAroundCenterFindsLongestPalindrome() {
    assertThat(LongestPalindromicSubstring.longestPalindrome("cbbd")).isEqualTo("bb");
  }

  @Test
  void singleCharacterIsItsOwnPalindrome() {
    assertThat(LongestPalindromicSubstring.longestPalindrome("a")).isEqualTo("a");
    assertThat(LongestPalindromicSubstring.longestPalindromeBrute("a")).isEqualTo("a");
  }

  @Test
  void oddLengthPalindromeIsFound() {
    assertThat(LongestPalindromicSubstring.longestPalindrome("racecar")).isEqualTo("racecar");
  }
}
