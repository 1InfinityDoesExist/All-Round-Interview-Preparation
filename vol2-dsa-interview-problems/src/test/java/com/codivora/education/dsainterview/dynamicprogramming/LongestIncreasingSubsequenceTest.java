package com.codivora.education.dsainterview.dynamicprogramming;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class LongestIncreasingSubsequenceTest {

  private static final int[] NUMS = {10, 9, 2, 5, 3, 7, 101, 18};

  @Test
  void quadraticDpFindsLisLength() {
    assertThat(LongestIncreasingSubsequence.lengthOfLIS(NUMS)).isEqualTo(4);
  }

  @Test
  void binarySearchOptimizationFindsLisLength() {
    assertThat(LongestIncreasingSubsequence.lengthOfLISOptimized(NUMS)).isEqualTo(4);
  }

  @Test
  void singleElementArrayHasLisLengthOne() {
    assertThat(LongestIncreasingSubsequence.lengthOfLIS(new int[] {5})).isEqualTo(1);
    assertThat(LongestIncreasingSubsequence.lengthOfLISOptimized(new int[] {5})).isEqualTo(1);
  }

  @Test
  void strictlyIncreasingArrayHasFullLisLength() {
    assertThat(LongestIncreasingSubsequence.lengthOfLIS(new int[] {1, 2, 3, 4})).isEqualTo(4);
  }
}
