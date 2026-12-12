package com.codivora.education.dsainterview.linkedstructures;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class SlidingWindowMaximumTest {

  private static final int[] NUMS = {1, 3, -1, -3, 5, 3, 6, 7};

  @Test
  void bruteForceComputesMaxOfEachWindow() {
    assertThat(SlidingWindowMaximum.maxSlidingWindowBrute(NUMS, 3))
        .containsExactly(3, 3, 5, 5, 6, 7);
  }

  @Test
  void monotonicDequeComputesMaxOfEachWindow() {
    assertThat(SlidingWindowMaximum.maxSlidingWindow(NUMS, 3)).containsExactly(3, 3, 5, 5, 6, 7);
  }

  @Test
  void windowSizeOneReturnsOriginalArray() {
    assertThat(SlidingWindowMaximum.maxSlidingWindow(NUMS, 1)).containsExactly(NUMS);
  }

  @Test
  void windowSizeEqualToArrayLengthReturnsSingleMax() {
    assertThat(SlidingWindowMaximum.maxSlidingWindow(NUMS, NUMS.length)).containsExactly(7);
  }
}
