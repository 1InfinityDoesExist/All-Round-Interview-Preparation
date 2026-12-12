package com.codivora.education.dsainterview.treesgraphs;

import com.codivora.education.dsainterview.support.TreeNode;

/** Chapter 5, Part 5, Problem 34: Symmetric Tree. */
public class SymmetricTree {

  public static boolean isSymmetric(TreeNode root) {
    if (root == null) return true;
    return isMirror(root.left, root.right);
  }

  private static boolean isMirror(TreeNode t1, TreeNode t2) {
    if (t1 == null && t2 == null) return true;
    if (t1 == null || t2 == null) return false;

    return (t1.val == t2.val) && isMirror(t1.left, t2.right) && isMirror(t1.right, t2.left);
  }
}
