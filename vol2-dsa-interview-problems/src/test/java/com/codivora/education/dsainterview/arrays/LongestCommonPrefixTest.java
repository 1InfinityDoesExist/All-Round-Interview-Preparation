package com.codivora.education.dsainterview.arrays;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class LongestCommonPrefixTest {

  @Test
  void bruteForceFindsCommonPrefix() {
    assertThat(
            LongestCommonPrefix.longestCommonPrefixBrute(new String[] {"flower", "flow", "flight"}))
        .isEqualTo("fl");
  }

  @Test
  void sortBasedApproachFindsCommonPrefix() {
    assertThat(LongestCommonPrefix.longestCommonPrefix(new String[] {"flower", "flow", "flight"}))
        .isEqualTo("fl");
  }

  @Test
  void noCommonPrefixReturnsEmptyString() {
    assertThat(LongestCommonPrefix.longestCommonPrefix(new String[] {"dog", "racecar", "car"}))
        .isEmpty();
    assertThat(LongestCommonPrefix.longestCommonPrefixBrute(new String[] {"dog", "racecar", "car"}))
        .isEmpty();
  }

  @Test
  void singleStringIsItsOwnPrefix() {
    assertThat(LongestCommonPrefix.longestCommonPrefix(new String[] {"alone"})).isEqualTo("alone");
  }
}
