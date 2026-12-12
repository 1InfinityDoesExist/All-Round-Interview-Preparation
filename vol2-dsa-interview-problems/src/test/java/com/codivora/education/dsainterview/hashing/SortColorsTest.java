package com.codivora.education.dsainterview.hashing;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class SortColorsTest {

  @Test
  void sortsZerosOnesAndTwosInPlace() {
    int[] nums = {2, 0, 2, 1, 1, 0};
    SortColors.sortColors(nums);
    assertThat(nums).containsExactly(0, 0, 1, 1, 2, 2);
  }

  @Test
  void alreadySortedArrayIsUnchanged() {
    int[] nums = {0, 1, 2};
    SortColors.sortColors(nums);
    assertThat(nums).containsExactly(0, 1, 2);
  }

  @Test
  void singleColorArrayIsUnchanged() {
    int[] nums = {1, 1, 1};
    SortColors.sortColors(nums);
    assertThat(nums).containsExactly(1, 1, 1);
  }
}
