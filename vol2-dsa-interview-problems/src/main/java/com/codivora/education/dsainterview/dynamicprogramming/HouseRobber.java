package com.codivora.education.dsainterview.dynamicprogramming;

/** Chapter 5, Part 6, Problem 41: House Robber. */
public class HouseRobber {

  public static int robMemo(int[] nums, int i, Integer[] memo) {
    if (i < 0) return 0;
    if (memo[i] != null) return memo[i];
    return memo[i] = Math.max(robMemo(nums, i - 1, memo), robMemo(nums, i - 2, memo) + nums[i]);
  }

  public static int rob(int[] nums) {
    if (nums.length == 0) return 0;
    int prev1 = 0, prev2 = 0; // prev1 = best up to i-1, prev2 = best up to i-2
    for (int num : nums) {
      int temp = prev1;
      prev1 = Math.max(prev2 + num, prev1);
      prev2 = temp;
    }
    return prev1;
  }
}
