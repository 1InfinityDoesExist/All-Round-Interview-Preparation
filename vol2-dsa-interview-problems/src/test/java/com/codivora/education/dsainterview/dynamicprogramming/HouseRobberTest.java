package com.codivora.education.dsainterview.dynamicprogramming;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class HouseRobberTest {

  @Test
  void memoizedTopDownFindsMaxNonAdjacentSum() {
    int[] nums = {1, 2, 3, 1};
    assertThat(HouseRobber.robMemo(nums, nums.length - 1, new Integer[nums.length])).isEqualTo(4);
  }

  @Test
  void bottomUpFindsMaxNonAdjacentSum() {
    assertThat(HouseRobber.rob(new int[] {1, 2, 3, 1})).isEqualTo(4);
  }

  @Test
  void secondExampleFindsMaxNonAdjacentSum() {
    assertThat(HouseRobber.rob(new int[] {2, 7, 9, 3, 1})).isEqualTo(12);
  }

  @Test
  void emptyHouseListYieldsZero() {
    assertThat(HouseRobber.rob(new int[] {})).isZero();
  }

  @Test
  void singleHouseYieldsItsOwnValue() {
    assertThat(HouseRobber.rob(new int[] {5})).isEqualTo(5);
  }
}
