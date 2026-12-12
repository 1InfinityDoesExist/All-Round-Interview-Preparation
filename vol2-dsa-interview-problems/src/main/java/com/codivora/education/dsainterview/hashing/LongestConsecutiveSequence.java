package com.codivora.education.dsainterview.hashing;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/** Chapter 5, Part 3, Problem 15: Longest Consecutive Sequence. */
public class LongestConsecutiveSequence {

  public static int longestConsecutiveBrute(int[] nums) {
    if (nums.length == 0) return 0;
    Arrays.sort(nums);
    int longest = 1, current = 1;
    for (int i = 1; i < nums.length; i++) {
      if (nums[i] == nums[i - 1] + 1) {
        current++;
      } else if (nums[i] != nums[i - 1]) {
        current = 1;
      }
      longest = Math.max(longest, current);
    }
    return longest;
  }

  public static int longestConsecutive(int[] nums) {
    Set<Integer> set = new HashSet<>();
    for (int num : nums) set.add(num);

    int longestStreak = 0;
    for (int num : set) {
      if (!set.contains(num - 1)) {
        int currentNum = num;
        int currentStreak = 1;
        while (set.contains(currentNum + 1)) {
          currentNum++;
          currentStreak++;
        }
        longestStreak = Math.max(longestStreak, currentStreak);
      }
    }
    return longestStreak;
  }
}
