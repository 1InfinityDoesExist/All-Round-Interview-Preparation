package com.codivora.education.dsainterview.arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** Chapter 5, Part 2, Problem 7: Merge Intervals. */
public class MergeIntervals {

  public static int[][] merge(int[][] intervals) {
    Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
    List<int[]> result = new ArrayList<>();

    int[] current = intervals[0];
    for (int i = 1; i < intervals.length; i++) {
      if (current[1] >= intervals[i][0]) {
        current[1] = Math.max(current[1], intervals[i][1]);
      } else {
        result.add(current);
        current = intervals[i];
      }
    }
    result.add(current);
    return result.toArray(new int[0][]);
  }
}
