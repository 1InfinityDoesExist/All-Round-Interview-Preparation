package com.codivora.education.dsainterview.hashing;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class ThreeSumTest {

  @Test
  void bruteForceFindsZeroSumTriplets() {
    List<List<Integer>> result = ThreeSum.threeSumBrute(new int[] {-1, 0, 1, 2, -1, -4});
    assertThat(result).containsExactlyInAnyOrder(List.of(-1, -1, 2), List.of(-1, 0, 1));
  }

  @Test
  void twoPointerFindsZeroSumTriplets() {
    List<List<Integer>> result = ThreeSum.threeSum(new int[] {-1, 0, 1, 2, -1, -4});
    assertThat(result).containsExactly(List.of(-1, -1, 2), List.of(-1, 0, 1));
  }

  @Test
  void noTripletsSumToZero() {
    assertThat(ThreeSum.threeSum(new int[] {0, 1, 1})).isEmpty();
    assertThat(ThreeSum.threeSumBrute(new int[] {0, 1, 1})).isEmpty();
  }
}
