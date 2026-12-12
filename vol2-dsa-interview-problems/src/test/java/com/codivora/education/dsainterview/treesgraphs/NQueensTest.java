package com.codivora.education.dsainterview.treesgraphs;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class NQueensTest {

  @Test
  void fourByFourBoardHasExactlyTwoSolutions() {
    List<List<String>> solutions = NQueens.solveNQueens(4);
    assertThat(solutions).hasSize(2);
    assertThat(solutions)
        .containsExactlyInAnyOrder(
            List.of(".Q..", "...Q", "Q...", "..Q."), List.of("..Q.", "Q...", "...Q", ".Q.."));
  }

  @Test
  void oneByOneBoardHasOneTrivialSolution() {
    assertThat(NQueens.solveNQueens(1)).containsExactly(List.of("Q"));
  }

  @Test
  void twoByTwoBoardHasNoSolution() {
    assertThat(NQueens.solveNQueens(2)).isEmpty();
  }
}
