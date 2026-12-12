package com.codivora.education.dsainterview.dynamicprogramming;

/** Chapter 5, Part 6, Problem 40: Climbing Stairs. */
public class ClimbingStairs {

  public static int climbStairsMemo(int n, Integer[] memo) {
    if (n <= 2) return n;
    if (memo[n] != null) return memo[n];
    return memo[n] = climbStairsMemo(n - 1, memo) + climbStairsMemo(n - 2, memo);
  }

  public static int climbStairs(int n) {
    if (n <= 2) return n;
    int first = 1, second = 2;
    for (int i = 3; i <= n; i++) {
      int third = first + second;
      first = second;
      second = third;
    }
    return second;
  }
}
