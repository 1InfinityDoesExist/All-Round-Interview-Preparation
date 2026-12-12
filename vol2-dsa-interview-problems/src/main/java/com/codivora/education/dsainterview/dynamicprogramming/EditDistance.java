package com.codivora.education.dsainterview.dynamicprogramming;

/** Chapter 5, Part 6, Problem 44: Edit Distance. */
public class EditDistance {

  public static int minDistanceMemo(String w1, String w2, int i, int j, Integer[][] memo) {
    if (i == 0) return j;
    if (j == 0) return i;
    if (memo[i][j] != null) return memo[i][j];

    if (w1.charAt(i - 1) == w2.charAt(j - 1)) {
      return memo[i][j] = minDistanceMemo(w1, w2, i - 1, j - 1, memo);
    }
    int replace = minDistanceMemo(w1, w2, i - 1, j - 1, memo);
    int delete = minDistanceMemo(w1, w2, i - 1, j, memo);
    int insert = minDistanceMemo(w1, w2, i, j - 1, memo);
    return memo[i][j] = 1 + Math.min(replace, Math.min(delete, insert));
  }

  public static int minDistance(String word1, String word2) {
    int m = word1.length(), n = word2.length();
    int[][] dp = new int[m + 1][n + 1];

    for (int i = 0; i <= m; i++) dp[i][0] = i;
    for (int j = 0; j <= n; j++) dp[0][j] = j;

    for (int i = 1; i <= m; i++) {
      for (int j = 1; j <= n; j++) {
        if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
          dp[i][j] = dp[i - 1][j - 1];
        } else {
          dp[i][j] = 1 + Math.min(dp[i - 1][j - 1], Math.min(dp[i - 1][j], dp[i][j - 1]));
        }
      }
    }
    return dp[m][n];
  }
}
