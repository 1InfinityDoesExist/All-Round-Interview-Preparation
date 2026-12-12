package com.codivora.education.dsainterview.linkedstructures;

import java.util.ArrayDeque;
import java.util.Deque;

/** Chapter 5, Part 4, Problem 22: Sliding Window Maximum. */
public class SlidingWindowMaximum {

  public static int[] maxSlidingWindowBrute(int[] nums, int k) {
    int n = nums.length;
    int[] res = new int[n - k + 1];
    for (int i = 0; i <= n - k; i++) {
      int max = Integer.MIN_VALUE;
      for (int j = i; j < i + k; j++) {
        max = Math.max(max, nums[j]);
      }
      res[i] = max;
    }
    return res;
  }

  public static int[] maxSlidingWindow(int[] nums, int k) {
    Deque<Integer> dq = new ArrayDeque<>();
    int n = nums.length;
    int[] res = new int[n - k + 1];

    for (int i = 0; i < n; i++) {
      while (!dq.isEmpty() && dq.peekFirst() <= i - k) {
        dq.pollFirst(); // out of window
      }
      while (!dq.isEmpty() && nums[dq.peekLast()] < nums[i]) {
        dq.pollLast(); // maintain decreasing order
      }
      dq.offerLast(i);

      if (i >= k - 1) {
        res[i - k + 1] = nums[dq.peekFirst()];
      }
    }
    return res;
  }
}
