package com.codivora.education.dsainterview.treesgraphs;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class WordSearchTest {

  private static char[][] board() {
    return new char[][] {
      {'A', 'B', 'C', 'E'},
      {'S', 'F', 'C', 'S'},
      {'A', 'D', 'E', 'E'}
    };
  }

  @Test
  void findsAWordThatSnakesThroughTheGrid() {
    assertThat(WordSearch.exist(board(), "ABCCED")).isTrue();
  }

  @Test
  void findsAShortWord() {
    assertThat(WordSearch.exist(board(), "SEE")).isTrue();
  }

  @Test
  void rejectsAWordThatWouldReuseACell() {
    assertThat(WordSearch.exist(board(), "ABCB")).isFalse();
  }
}
