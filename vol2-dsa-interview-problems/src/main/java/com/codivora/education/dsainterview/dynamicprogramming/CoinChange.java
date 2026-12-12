package com.codivora.education.dsainterview.dynamicprogramming;

import java.util.Arrays;

/** Chapter 5, Part 6, Problem 42: Coin Change. */
public class CoinChange {

  public static int coinChangeMemo(int[] coins, int amount, Integer[] memo) {
    if (amount == 0) return 0;
    if (amount < 0) return -1;
    if (memo[amount] != null) return memo[amount];

    int min = Integer.MAX_VALUE;
    for (int c : coins) {
      int res = coinChangeMemo(coins, amount - c, memo);
      if (res >= 0) min = Math.min(min, res + 1);
    }
    return memo[amount] = (min == Integer.MAX_VALUE) ? -1 : min;
  }

  public static int coinChange(int[] coins, int amount) {
    int[] dp = new int[amount + 1];
    Arrays.fill(dp, amount + 1); // use amount+1 as a stand-in for "infinity"
    dp[0] = 0;

    for (int a = 1; a <= amount; a++) {
      for (int c : coins) {
        if (a - c >= 0) {
          dp[a] = Math.min(dp[a], 1 + dp[a - c]);
        }
      }
    }
    return dp[amount] > amount ? -1 : dp[amount];
  }
}
