package com.codivora.education.dsainterview.arrays;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class MaximumSubarrayTest {

  private static final int[] NUMS = {-2, 1, -3, 4, -1, 2, 1, -5, 4};

  @Test
  void bruteForceFindsMaxSubarraySum() {
    assertThat(MaximumSubarray.maxSubArrayBrute(NUMS)).isEqualTo(6);
  }

  @Test
  void optimizedKadaneFindsMaxSubarraySum() {
    assertThat(MaximumSubarray.maxSubArray(NUMS)).isEqualTo(6);
  }

  @Test
  void singleElementArrayReturnsThatElement() {
    assertThat(MaximumSubarray.maxSubArray(new int[] {1})).isEqualTo(1);
    assertThat(MaximumSubarray.maxSubArrayBrute(new int[] {1})).isEqualTo(1);
  }

  @Test
  void allNegativeArrayReturnsLeastNegativeElement() {
    assertThat(MaximumSubarray.maxSubArray(new int[] {-3, -1, -2})).isEqualTo(-1);
  }
}
