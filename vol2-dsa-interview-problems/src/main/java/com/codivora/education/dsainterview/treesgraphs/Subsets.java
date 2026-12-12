package com.codivora.education.dsainterview.treesgraphs;

import java.util.ArrayList;
import java.util.List;

/** Chapter 5, Part 5, Problem 35: Subsets. */
public class Subsets {

  public static List<List<Integer>> subsets(int[] nums) {
    List<List<Integer>> res = new ArrayList<>();
    backtrack(0, nums, new ArrayList<>(), res);
    return res;
  }

  private static void backtrack(
      int start, int[] nums, List<Integer> path, List<List<Integer>> res) {
    res.add(new ArrayList<>(path)); // every path so far is a valid subset
    for (int i = start; i < nums.length; i++) {
      path.add(nums[i]);
      backtrack(i + 1, nums, path, res);
      path.remove(path.size() - 1); // undo the choice
    }
  }
}
