package com.codivora.education.dsainterview.arrays;

/** Chapter 5, Part 2, Problem 6: Trapping Rain Water. */
public class TrappingRainWater {

  public static int trapBrute(int[] height) {
    int n = height.length, water = 0;
    for (int i = 0; i < n; i++) {
      int leftMax = 0, rightMax = 0;
      for (int j = i; j >= 0; j--) leftMax = Math.max(leftMax, height[j]);
      for (int j = i; j < n; j++) rightMax = Math.max(rightMax, height[j]);
      water += Math.min(leftMax, rightMax) - height[i];
    }
    return water;
  }

  public static int trap(int[] height) {
    int left = 0, right = height.length - 1;
    int leftMax = 0, rightMax = 0, water = 0;

    while (left < right) {
      if (height[left] < height[right]) {
        if (height[left] >= leftMax) leftMax = height[left];
        else water += leftMax - height[left];
        left++;
      } else {
        if (height[right] >= rightMax) rightMax = height[right];
        else water += rightMax - height[right];
        right--;
      }
    }
    return water;
  }
}
