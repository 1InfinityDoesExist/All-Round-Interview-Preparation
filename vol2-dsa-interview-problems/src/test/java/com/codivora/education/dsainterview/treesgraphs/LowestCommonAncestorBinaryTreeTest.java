package com.codivora.education.dsainterview.treesgraphs;

import static org.assertj.core.api.Assertions.assertThat;

import com.codivora.education.dsainterview.support.TreeNode;
import org.junit.jupiter.api.Test;

class LowestCommonAncestorBinaryTreeTest {

  private final TreeNode root = new TreeNode(3);
  private final TreeNode five = new TreeNode(5);
  private final TreeNode one = new TreeNode(1);
  private final TreeNode six = new TreeNode(6);
  private final TreeNode two = new TreeNode(2);
  private final TreeNode zero = new TreeNode(0);
  private final TreeNode eight = new TreeNode(8);
  private final TreeNode seven = new TreeNode(7);
  private final TreeNode four = new TreeNode(4);

  LowestCommonAncestorBinaryTreeTest() {
    root.left = five;
    root.right = one;
    five.left = six;
    five.right = two;
    one.left = zero;
    one.right = eight;
    two.left = seven;
    two.right = four;
  }

  @Test
  void ancestorsInDifferentSubtreesReturnTheRoot() {
    assertThat(LowestCommonAncestorBinaryTree.lowestCommonAncestor(root, five, one))
        .isEqualTo(root);
  }

  @Test
  void aDescendantNodeItselfIsTheAncestor() {
    assertThat(LowestCommonAncestorBinaryTree.lowestCommonAncestor(root, five, four))
        .isEqualTo(five);
  }

  @Test
  void twoLeavesInTheSameSubtreeShareTheirParentSubtreeRoot() {
    assertThat(LowestCommonAncestorBinaryTree.lowestCommonAncestor(root, seven, four))
        .isEqualTo(two);
  }
}
