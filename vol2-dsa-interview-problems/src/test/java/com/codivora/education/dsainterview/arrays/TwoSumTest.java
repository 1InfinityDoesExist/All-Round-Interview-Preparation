package com.codivora.education.dsainterview.arrays;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class TwoSumTest {

  @Test
  void bruteForceFindsIndicesOfComplementPair() {
    assertThat(TwoSum.twoSumBrute(new int[] {2, 7, 11, 15}, 9)).containsExactly(0, 1);
  }

  @Test
  void optimizedFindsIndicesOfComplementPair() {
    assertThat(TwoSum.twoSum(new int[] {2, 7, 11, 15}, 9)).containsExactly(0, 1);
  }

  @Test
  void bothAgreeOnAnotherTarget() {
    int[] nums = {3, 2, 4};
    assertThat(TwoSum.twoSumBrute(nums, 6)).containsExactly(1, 2);
    assertThat(TwoSum.twoSum(nums, 6)).containsExactly(1, 2);
  }

  @Test
  void noValidPairReturnsSentinel() {
    assertThat(TwoSum.twoSum(new int[] {1, 2}, 100)).containsExactly(-1, -1);
    assertThat(TwoSum.twoSumBrute(new int[] {1, 2}, 100)).containsExactly(-1, -1);
  }
}
