package com.codivora.education.dsainterview.arrays;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class MergeIntervalsTest {

  @Test
  void mergesOverlappingIntervals() {
    int[][] result = MergeIntervals.merge(new int[][] {{1, 3}, {2, 6}, {8, 10}, {15, 18}});
    assertThat(result).isDeepEqualTo(new int[][] {{1, 6}, {8, 10}, {15, 18}});
  }

  @Test
  void touchingIntervalsAreMerged() {
    int[][] result = MergeIntervals.merge(new int[][] {{1, 4}, {4, 5}});
    assertThat(result).isDeepEqualTo(new int[][] {{1, 5}});
  }

  @Test
  void singleIntervalIsReturnedAsIs() {
    int[][] result = MergeIntervals.merge(new int[][] {{1, 4}});
    assertThat(result).isDeepEqualTo(new int[][] {{1, 4}});
  }
}
