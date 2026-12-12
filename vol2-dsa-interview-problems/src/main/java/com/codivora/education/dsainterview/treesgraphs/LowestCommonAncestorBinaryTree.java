package com.codivora.education.dsainterview.treesgraphs;

import com.codivora.education.dsainterview.support.TreeNode;

/** Chapter 5, Part 5, Problem 32: Lowest Common Ancestor of a Binary Tree. */
public class LowestCommonAncestorBinaryTree {

  public static TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
    if (root == null || root == p || root == q) return root;

    TreeNode left = lowestCommonAncestor(root.left, p, q);
    TreeNode right = lowestCommonAncestor(root.right, p, q);

    if (left != null && right != null) return root; // found on both sides -> this is the LCA
    return (left != null) ? left : right;
  }
}
