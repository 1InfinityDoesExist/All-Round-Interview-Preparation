package com.codivora.education.dsainterview.hashing;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class FourSumTest {

  @Test
  void findsAllUniqueQuadrupletsSummingToTarget() {
    List<List<Integer>> result = FourSum.fourSum(new int[] {1, 0, -1, 0, -2, 2}, 0);
    assertThat(result)
        .containsExactly(List.of(-2, -1, 1, 2), List.of(-2, 0, 0, 2), List.of(-1, 0, 0, 1));
  }

  @Test
  void tooFewElementsReturnsEmptyList() {
    assertThat(FourSum.fourSum(new int[] {0, 0, 0}, 0)).isEmpty();
  }
}
