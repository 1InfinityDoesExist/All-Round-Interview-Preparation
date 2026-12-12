package com.codivora.education.dsainterview.dynamicprogramming;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class UniquePathsTest {

  @Test
  void pureRecursionCountsPaths() {
    assertThat(UniquePaths.uniquePathsRecursive(0, 0, 3, 7)).isEqualTo(28);
  }

  @Test
  void memoizedTopDownCountsPaths() {
    assertThat(UniquePaths.uniquePaths(3, 7)).isEqualTo(28);
  }

  @Test
  void tabulatedBottomUpCountsPaths() {
    assertThat(UniquePaths.uniquePathsTabulation(3, 7)).isEqualTo(28);
  }

  @Test
  void closedFormCombinatoricsCountsPaths() {
    assertThat(UniquePaths.uniquePathsMath(3, 7)).isEqualTo(28);
  }

  @Test
  void singleCellGridHasExactlyOnePath() {
    assertThat(UniquePaths.uniquePathsTabulation(1, 1)).isEqualTo(1);
    assertThat(UniquePaths.uniquePathsRecursive(0, 0, 1, 1)).isEqualTo(1);
  }
}
