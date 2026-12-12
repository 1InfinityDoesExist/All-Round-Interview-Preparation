package com.codivora.education.dsainterview.dynamicprogramming;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class ClimbingStairsTest {

  @Test
  void memoizedTopDownCountsDistinctWaysToClimb() {
    assertThat(ClimbingStairs.climbStairsMemo(5, new Integer[6])).isEqualTo(8);
  }

  @Test
  void bottomUpCountsDistinctWaysToClimb() {
    assertThat(ClimbingStairs.climbStairs(5)).isEqualTo(8);
  }

  @Test
  void twoStepsHasTwoWays() {
    assertThat(ClimbingStairs.climbStairs(2)).isEqualTo(2);
  }

  @Test
  void oneStepHasOneWay() {
    assertThat(ClimbingStairs.climbStairs(1)).isEqualTo(1);
  }
}
