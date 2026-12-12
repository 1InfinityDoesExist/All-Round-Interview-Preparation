package com.codivora.education.dsainterview.arrays;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class TrappingRainWaterTest {

  private static final int[] HEIGHT = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};

  @Test
  void bruteForceComputesTrappedWater() {
    assertThat(TrappingRainWater.trapBrute(HEIGHT)).isEqualTo(6);
  }

  @Test
  void twoPointerComputesTrappedWater() {
    assertThat(TrappingRainWater.trap(HEIGHT)).isEqualTo(6);
  }

  @Test
  void emptyElevationMapTrapsNoWater() {
    assertThat(TrappingRainWater.trap(new int[] {})).isZero();
    assertThat(TrappingRainWater.trapBrute(new int[] {})).isZero();
  }

  @Test
  void monotonicIncreasingElevationTrapsNoWater() {
    assertThat(TrappingRainWater.trap(new int[] {1, 2, 3, 4, 5})).isZero();
  }
}
