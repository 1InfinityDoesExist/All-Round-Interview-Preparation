package com.codivora.education.dsainterview.hashing;

/** Chapter 5, Part 3, Problem 16: Sort Colors (Dutch National Flag). */
public class SortColors {

  public static void sortColors(int[] nums) {
    int low = 0, mid = 0, high = nums.length - 1;

    while (mid <= high) {
      if (nums[mid] == 0) {
        swap(nums, low, mid);
        low++;
        mid++;
      } else if (nums[mid] == 1) {
        mid++;
      } else {
        swap(nums, mid, high);
        high--;
        // note: don't advance mid here — the swapped-in value is unexamined
      }
    }
  }

  private static void swap(int[] nums, int i, int j) {
    int temp = nums[i];
    nums[i] = nums[j];
    nums[j] = temp;
  }
}
