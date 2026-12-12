package com.codivora.education.dsainterview.treesgraphs;

import static org.assertj.core.api.Assertions.assertThat;

import com.codivora.education.dsainterview.support.TreeNode;
import java.util.List;
import org.junit.jupiter.api.Test;

class LevelOrderTraversalTest {

  @Test
  void groupsNodeValuesByLevel() {
    TreeNode root = new TreeNode(4);
    root.left = new TreeNode(2);
    root.right = new TreeNode(7);
    root.left.left = new TreeNode(1);
    root.left.right = new TreeNode(3);
    root.right.left = new TreeNode(6);
    root.right.right = new TreeNode(9);

    assertThat(LevelOrderTraversal.levelOrder(root))
        .containsExactly(List.of(4), List.of(2, 7), List.of(1, 3, 6, 9));
  }

  @Test
  void emptyTreeReturnsEmptyList() {
    assertThat(LevelOrderTraversal.levelOrder(null)).isEmpty();
  }

  @Test
  void singleNodeTreeReturnsOneLevel() {
    assertThat(LevelOrderTraversal.levelOrder(new TreeNode(1))).containsExactly(List.of(1));
  }
}
