package com.codivora.education.dsainterview.treesgraphs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** Chapter 5, Part 5, Problem 38: N-Queens. */
public class NQueens {

  public static List<List<String>> solveNQueens(int n) {
    List<List<String>> res = new ArrayList<>();
    char[][] board = new char[n][n];
    for (char[] row : board) Arrays.fill(row, '.');
    backtrack(0, board, res);
    return res;
  }

  private static void backtrack(int row, char[][] board, List<List<String>> res) {
    if (row == board.length) {
      List<String> solution = new ArrayList<>();
      for (char[] r : board) solution.add(new String(r));
      res.add(solution);
      return;
    }

    for (int col = 0; col < board.length; col++) {
      if (isSafe(board, row, col)) {
        board[row][col] = 'Q';
        backtrack(row + 1, board, res);
        board[row][col] = '.'; // backtrack
      }
    }
  }

  private static boolean isSafe(char[][] board, int row, int col) {
    for (int i = 0; i < row; i++) {
      if (board[i][col] == 'Q') return false; // same column
    }
    for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {
      if (board[i][j] == 'Q') return false; // upper-left diagonal
    }
    for (int i = row - 1, j = col + 1; i >= 0 && j < board.length; i--, j++) {
      if (board[i][j] == 'Q') return false; // upper-right diagonal
    }
    return true;
  }
}
