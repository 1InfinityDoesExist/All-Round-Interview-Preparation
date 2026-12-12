package com.codivora.education.dsainterview.dynamicprogramming;

import java.util.Arrays;

/** Chapter 5, Part 6, Problem 45: Unique Paths. */
public class UniquePaths {

  public static int uniquePathsRecursive(int i, int j, int m, int n) {
    if (i == m - 1 && j == n - 1) return 1;
    if (i >= m || j >= n) return 0;
    return uniquePathsRecursive(i + 1, j, m, n) + uniquePathsRecursive(i, j + 1, m, n);
  }

  public static int uniquePaths(int m, int n) {
    Integer[][] dp = new Integer[m][n];
    return solve(0, 0, m, n, dp);
  }

  private static int solve(int i, int j, int m, int n, Integer[][] dp) {
    if (i == m - 1 && j == n - 1) return 1;
    if (i >= m || j >= n) return 0;
    if (dp[i][j] != null) return dp[i][j];
    return dp[i][j] = solve(i + 1, j, m, n, dp) + solve(i, j + 1, m, n, dp);
  }

  public static int uniquePathsTabulation(int m, int n) {
    int[][] dp = new int[m][n];
    for (int[] row : dp) Arrays.fill(row, 1); // top row and left column are all 1

    for (int i = 1; i < m; i++) {
      for (int j = 1; j < n; j++) {
        dp[i][j] = dp[i - 1][j] + dp[i][j - 1];
      }
    }
    return dp[m - 1][n - 1];
  }

  public static int uniquePathsMath(int m, int n) {
    long ans = 1;
    int totalSteps = m + n - 2;
    int r = m - 1;
    for (int i = 1; i <= r; i++) {
      ans = ans * (totalSteps - r + i) / i;
    }
    return (int) ans;
  }
}
