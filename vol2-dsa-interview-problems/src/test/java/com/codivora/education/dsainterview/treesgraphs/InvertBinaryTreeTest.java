package com.codivora.education.dsainterview.treesgraphs;

import static org.assertj.core.api.Assertions.assertThat;

import com.codivora.education.dsainterview.support.TreeNode;
import java.util.List;
import org.junit.jupiter.api.Test;

class InvertBinaryTreeTest {

  private static TreeNode sampleTree() {
    TreeNode root = new TreeNode(4);
    root.left = new TreeNode(2);
    root.right = new TreeNode(7);
    root.left.left = new TreeNode(1);
    root.left.right = new TreeNode(3);
    root.right.left = new TreeNode(6);
    root.right.right = new TreeNode(9);
    return root;
  }

  @Test
  void mirrorsEveryLeftAndRightChild() {
    TreeNode inverted = InvertBinaryTree.invertTree(sampleTree());
    List<List<Integer>> levels = LevelOrderTraversal.levelOrder(inverted);
    assertThat(levels).containsExactly(List.of(4), List.of(7, 2), List.of(9, 6, 3, 1));
  }

  @Test
  void emptyTreeInvertsToNull() {
    assertThat(InvertBinaryTree.invertTree(null)).isNull();
  }

  @Test
  void singleNodeTreeIsUnchanged() {
    TreeNode single = new TreeNode(5);
    TreeNode result = InvertBinaryTree.invertTree(single);
    assertThat(result.val).isEqualTo(5);
    assertThat(result.left).isNull();
    assertThat(result.right).isNull();
  }
}
