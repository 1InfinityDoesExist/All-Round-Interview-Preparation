package com.codivora.education.dsainterview.hashing;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

/** Chapter 5, Part 3, Problem 19: Top K Frequent Elements. */
public class TopKFrequentElements {

  public static int[] topKFrequentBrute(int[] nums, int k) {
    Map<Integer, Integer> count = new HashMap<>();
    for (int num : nums) count.put(num, count.getOrDefault(num, 0) + 1);

    List<Integer> keys = new ArrayList<>(count.keySet());
    keys.sort((a, b) -> count.get(b) - count.get(a));

    int[] res = new int[k];
    for (int i = 0; i < k; i++) res[i] = keys.get(i);
    return res;
  }

  public static int[] topKFrequent(int[] nums, int k) {
    Map<Integer, Integer> count = new HashMap<>();
    for (int num : nums) count.put(num, count.getOrDefault(num, 0) + 1);

    PriorityQueue<Integer> heap = new PriorityQueue<>((a, b) -> count.get(a) - count.get(b));
    for (int key : count.keySet()) {
      heap.offer(key);
      if (heap.size() > k) heap.poll();
    }

    int[] res = new int[k];
    for (int i = k - 1; i >= 0; i--) {
      res[i] = heap.poll();
    }
    return res;
  }
}
