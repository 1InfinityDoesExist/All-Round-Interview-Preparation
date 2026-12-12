package com.codivora.education.dsainterview.arrays;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class LongestSubstringWithoutRepeatingCharactersTest {

  @Test
  void bruteForceFindsLongestUniqueSubstringLength() {
    assertThat(LongestSubstringWithoutRepeatingCharacters.lengthOfLongestSubstringBrute("abcabcbb"))
        .isEqualTo(3);
  }

  @Test
  void slidingWindowFindsLongestUniqueSubstringLength() {
    assertThat(LongestSubstringWithoutRepeatingCharacters.lengthOfLongestSubstring("abcabcbb"))
        .isEqualTo(3);
  }

  @Test
  void allSameCharacterGivesLengthOne() {
    assertThat(LongestSubstringWithoutRepeatingCharacters.lengthOfLongestSubstring("bbbbb"))
        .isEqualTo(1);
  }

  @Test
  void emptyStringGivesLengthZero() {
    assertThat(LongestSubstringWithoutRepeatingCharacters.lengthOfLongestSubstring("")).isZero();
    assertThat(LongestSubstringWithoutRepeatingCharacters.lengthOfLongestSubstringBrute(""))
        .isZero();
  }
}
