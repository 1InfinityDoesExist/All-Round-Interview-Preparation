package com.codivora.education.dsainterview.treesgraphs;

import static org.assertj.core.api.Assertions.assertThat;

import com.codivora.education.dsainterview.support.TreeNode;
import org.junit.jupiter.api.Test;

class DiameterOfBinaryTreeTest {

  @Test
  void longestPathMayNotPassThroughTheRoot() {
    TreeNode root = new TreeNode(1);
    root.left = new TreeNode(2);
    root.right = new TreeNode(3);
    root.left.left = new TreeNode(4);
    root.left.right = new TreeNode(5);

    assertThat(new DiameterOfBinaryTree().diameterOfBinaryTree(root)).isEqualTo(3);
  }

  @Test
  void singleNodeTreeHasZeroDiameter() {
    assertThat(new DiameterOfBinaryTree().diameterOfBinaryTree(new TreeNode(1))).isZero();
  }

  @Test
  void emptyTreeHasZeroDiameter() {
    assertThat(new DiameterOfBinaryTree().diameterOfBinaryTree(null)).isZero();
  }
}
