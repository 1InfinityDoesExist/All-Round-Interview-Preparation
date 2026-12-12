package com.codivora.education.dsainterview.treesgraphs;

import static org.assertj.core.api.Assertions.assertThat;

import com.codivora.education.dsainterview.support.TreeNode;
import org.junit.jupiter.api.Test;

class SymmetricTreeTest {

  @Test
  void mirroredSubtreesAreSymmetric() {
    TreeNode root = new TreeNode(1);
    root.left = new TreeNode(2);
    root.right = new TreeNode(2);
    root.left.left = new TreeNode(3);
    root.left.right = new TreeNode(4);
    root.right.left = new TreeNode(4);
    root.right.right = new TreeNode(3);

    assertThat(SymmetricTree.isSymmetric(root)).isTrue();
  }

  @Test
  void asymmetricSubtreesAreRejected() {
    TreeNode root = new TreeNode(1);
    root.left = new TreeNode(2);
    root.right = new TreeNode(2);
    root.left.right = new TreeNode(3);
    root.right.right = new TreeNode(3);

    assertThat(SymmetricTree.isSymmetric(root)).isFalse();
  }

  @Test
  void emptyTreeIsSymmetric() {
    assertThat(SymmetricTree.isSymmetric(null)).isTrue();
  }
}
