package com.codivora.education.dsainterview.arrays;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class MoveZeroesTest {

  @Test
  void bruteForceMovesZeroesToEnd() {
    int[] nums = {0, 1, 0, 3, 12};
    MoveZeroes.moveZeroesBrute(nums);
    assertThat(nums).containsExactly(1, 3, 12, 0, 0);
  }

  @Test
  void optimizedMovesZeroesToEnd() {
    int[] nums = {0, 1, 0, 3, 12};
    MoveZeroes.moveZeroes(nums);
    assertThat(nums).containsExactly(1, 3, 12, 0, 0);
  }

  @Test
  void allZeroesArrayStaysAllZeroes() {
    int[] nums = {0, 0, 0};
    MoveZeroes.moveZeroes(nums);
    assertThat(nums).containsExactly(0, 0, 0);
  }

  @Test
  void noZeroesArrayIsUnchanged() {
    int[] nums = {1, 2, 3};
    MoveZeroes.moveZeroes(nums);
    assertThat(nums).containsExactly(1, 2, 3);
  }
}
