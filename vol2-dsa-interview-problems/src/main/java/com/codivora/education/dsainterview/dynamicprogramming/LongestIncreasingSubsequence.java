package com.codivora.education.dsainterview.dynamicprogramming;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/** Chapter 5, Part 6, Problem 43: Longest Increasing Subsequence (LIS). */
public class LongestIncreasingSubsequence {

  public static int lengthOfLIS(int[] nums) {
    int n = nums.length;
    int[] dp = new int[n];
    Arrays.fill(dp, 1);
    int maxLen = 1;

    for (int i = 1; i < n; i++) {
      for (int j = 0; j < i; j++) {
        if (nums[j] < nums[i]) {
          dp[i] = Math.max(dp[i], dp[j] + 1);
        }
      }
      maxLen = Math.max(maxLen, dp[i]);
    }
    return maxLen;
  }

  public static int lengthOfLISOptimized(int[] nums) {
    List<Integer> tails = new ArrayList<>();
    for (int num : nums) {
      int pos = Collections.binarySearch(tails, num);
      if (pos < 0) pos = -(pos + 1); // insertion point
      if (pos == tails.size()) {
        tails.add(num);
      } else {
        tails.set(pos, num);
      }
    }
    return tails.size();
  }
}
