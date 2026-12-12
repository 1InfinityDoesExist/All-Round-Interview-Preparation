package com.codivora.education.dsainterview.support;

/**
 * Standard binary tree node definition, as given at the start of Part 5 ("Trees, Graphs &
 * Recursion/Backtracking") of Chapter 5, DSA & Coding Interview Mastery.
 */
public class TreeNode {
  public int val;
  public TreeNode left;
  public TreeNode right;

  public TreeNode(int val) {
    this.val = val;
  }

  public TreeNode(int val, TreeNode left, TreeNode right) {
    this.val = val;
    this.left = left;
    this.right = right;
  }
}
