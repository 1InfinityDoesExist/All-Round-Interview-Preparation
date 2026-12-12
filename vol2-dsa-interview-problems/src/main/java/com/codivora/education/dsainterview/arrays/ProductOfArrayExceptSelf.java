package com.codivora.education.dsainterview.arrays;

/** Chapter 5, Part 2, Problem 9: Product of Array Except Self. */
public class ProductOfArrayExceptSelf {

  public static int[] productExceptSelfBrute(int[] nums) {
    int n = nums.length;
    int[] res = new int[n];
    for (int i = 0; i < n; i++) {
      int product = 1;
      for (int j = 0; j < n; j++) {
        if (i != j) product *= nums[j];
      }
      res[i] = product;
    }
    return res;
  }

  public static int[] productExceptSelf(int[] nums) {
    int n = nums.length;
    int[] res = new int[n];

    res[0] = 1;
    for (int i = 1; i < n; i++) {
      res[i] = res[i - 1] * nums[i - 1];
    }

    int suffix = 1;
    for (int i = n - 1; i >= 0; i--) {
      res[i] *= suffix;
      suffix *= nums[i];
    }
    return res;
  }
}
