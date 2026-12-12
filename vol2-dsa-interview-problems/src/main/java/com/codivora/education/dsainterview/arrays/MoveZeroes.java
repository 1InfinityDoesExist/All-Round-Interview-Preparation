package com.codivora.education.dsainterview.arrays;

/** Chapter 5, Part 2, Problem 4: Move Zeroes. */
public class MoveZeroes {

  public static void moveZeroesBrute(int[] nums) {
    int[] temp = new int[nums.length];
    int index = 0;
    for (int num : nums) {
      if (num != 0) temp[index++] = num;
    }
    System.arraycopy(temp, 0, nums, 0, nums.length);
  }

  public static void moveZeroes(int[] nums) {
    int insertPos = 0;
    for (int num : nums) {
      if (num != 0) {
        nums[insertPos++] = num;
      }
    }
    while (insertPos < nums.length) {
      nums[insertPos++] = 0;
    }
  }
}
