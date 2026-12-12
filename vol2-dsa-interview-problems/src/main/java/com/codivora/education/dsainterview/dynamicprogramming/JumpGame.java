package com.codivora.education.dsainterview.dynamicprogramming;

/** Chapter 5, Part 6, Problem 46: Jump Game (Greedy). */
public class JumpGame {

  public static boolean canJump(int[] nums) {
    int reachable = 0;
    for (int i = 0; i < nums.length; i++) {
      if (i > reachable) return false; // this index is unreachable
      reachable = Math.max(reachable, i + nums[i]);
    }
    return true;
  }
}
