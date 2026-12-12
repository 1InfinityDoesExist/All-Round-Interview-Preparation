package com.codivora.education.dsainterview.arrays;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class RotateArrayTest {

  @Test
  void bruteForceRotatesRightByK() {
    int[] nums = {1, 2, 3, 4, 5, 6, 7};
    RotateArray.rotateBrute(nums, 3);
    assertThat(nums).containsExactly(5, 6, 7, 1, 2, 3, 4);
  }

  @Test
  void optimizedReversalTrickRotatesRightByK() {
    int[] nums = {1, 2, 3, 4, 5, 6, 7};
    RotateArray.rotate(nums, 3);
    assertThat(nums).containsExactly(5, 6, 7, 1, 2, 3, 4);
  }

  @Test
  void kLargerThanLengthWrapsAround() {
    int[] nums = {1, 2, 3, 4, 5, 6, 7};
    RotateArray.rotate(nums, 10); // equivalent to k = 3
    assertThat(nums).containsExactly(5, 6, 7, 1, 2, 3, 4);
  }

  @Test
  void kEqualToLengthLeavesArrayUnchanged() {
    int[] nums = {1, 2, 3, 4, 5};
    RotateArray.rotate(nums, 5);
    assertThat(nums).containsExactly(1, 2, 3, 4, 5);
  }
}
