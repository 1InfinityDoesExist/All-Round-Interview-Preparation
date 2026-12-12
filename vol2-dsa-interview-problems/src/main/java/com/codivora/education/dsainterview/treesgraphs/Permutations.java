package com.codivora.education.dsainterview.treesgraphs;

import java.util.ArrayList;
import java.util.List;

/** Chapter 5, Part 5, Problem 36: Permutations. */
public class Permutations {

  public static List<List<Integer>> permute(int[] nums) {
    List<List<Integer>> res = new ArrayList<>();
    backtrack(nums, new ArrayList<>(), res);
    return res;
  }

  private static void backtrack(int[] nums, List<Integer> path, List<List<Integer>> res) {
    if (path.size() == nums.length) {
      res.add(new ArrayList<>(path));
      return;
    }
    for (int num : nums) {
      if (path.contains(num)) continue; // already used
      path.add(num);
      backtrack(nums, path, res);
      path.remove(path.size() - 1);
    }
  }
}
