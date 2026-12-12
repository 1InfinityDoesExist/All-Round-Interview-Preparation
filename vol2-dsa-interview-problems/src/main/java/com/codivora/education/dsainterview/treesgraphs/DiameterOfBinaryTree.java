package com.codivora.education.dsainterview.treesgraphs;

import com.codivora.education.dsainterview.support.TreeNode;

/** Chapter 5, Part 5, Problem 33: Diameter of Binary Tree. */
public class DiameterOfBinaryTree {
  private int maxDiameter = 0;

  public int diameterOfBinaryTree(TreeNode root) {
    maxDepth(root);
    return maxDiameter;
  }

  private int maxDepth(TreeNode node) {
    if (node == null) return 0;
    int left = maxDepth(node.left);
    int right = maxDepth(node.right);
    maxDiameter = Math.max(maxDiameter, left + right); // update global max
    return 1 + Math.max(left, right);
  }
}
