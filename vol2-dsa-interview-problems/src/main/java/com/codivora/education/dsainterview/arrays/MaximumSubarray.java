package com.codivora.education.dsainterview.arrays;

/** Chapter 5, Part 2, Problem 3: Maximum Subarray (Kadane's Algorithm). */
public class MaximumSubarray {

  public static int maxSubArrayBrute(int[] nums) {
    int max = Integer.MIN_VALUE;
    for (int i = 0; i < nums.length; i++) {
      int sum = 0;
      for (int j = i; j < nums.length; j++) {
        sum += nums[j];
        max = Math.max(max, sum);
      }
    }
    return max;
  }

  public static int maxSubArray(int[] nums) {
    int maxSum = nums[0], currSum = nums[0];
    for (int i = 1; i < nums.length; i++) {
      currSum = Math.max(nums[i], currSum + nums[i]);
      maxSum = Math.max(maxSum, currSum);
    }
    return maxSum;
  }
}
