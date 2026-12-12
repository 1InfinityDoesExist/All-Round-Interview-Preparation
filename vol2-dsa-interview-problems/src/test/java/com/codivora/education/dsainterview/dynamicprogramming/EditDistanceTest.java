package com.codivora.education.dsainterview.dynamicprogramming;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class EditDistanceTest {

  @Test
  void memoizedTopDownFindsMinimumEdits() {
    String w1 = "horse", w2 = "ros";
    assertThat(
            EditDistance.minDistanceMemo(
                w1, w2, w1.length(), w2.length(), new Integer[w1.length() + 1][w2.length() + 1]))
        .isEqualTo(3);
  }

  @Test
  void tabulatedBottomUpFindsMinimumEdits() {
    assertThat(EditDistance.minDistance("horse", "ros")).isEqualTo(3);
  }

  @Test
  void identicalStringsNeedNoEdits() {
    assertThat(EditDistance.minDistance("abc", "abc")).isZero();
  }

  @Test
  void emptyStringNeedsInsertionsForEveryCharacter() {
    assertThat(EditDistance.minDistance("", "abc")).isEqualTo(3);
  }
}
