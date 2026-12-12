package com.codivora.education.dsainterview.linkedstructures;

import static org.assertj.core.api.Assertions.assertThat;

import com.codivora.education.dsainterview.support.ListNode;
import org.junit.jupiter.api.Test;

class RemoveNthNodeFromEndOfListTest {

  @Test
  void bruteForceRemovesNthFromEnd() {
    ListNode result =
        RemoveNthNodeFromEndOfList.removeNthFromEndBrute(ListNode.of(1, 2, 3, 4, 5), 2);
    assertThat(ListNode.toArray(result)).containsExactly(1, 2, 3, 5);
  }

  @Test
  void twoPointerGapRemovesNthFromEnd() {
    ListNode result = RemoveNthNodeFromEndOfList.removeNthFromEnd(ListNode.of(1, 2, 3, 4, 5), 2);
    assertThat(ListNode.toArray(result)).containsExactly(1, 2, 3, 5);
  }

  @Test
  void removingTheOnlyNodeYieldsEmptyList() {
    ListNode result = RemoveNthNodeFromEndOfList.removeNthFromEnd(ListNode.of(1), 1);
    assertThat(result).isNull();
  }

  @Test
  void removingTheHeadNodeWorksCorrectly() {
    ListNode result = RemoveNthNodeFromEndOfList.removeNthFromEnd(ListNode.of(1, 2), 2);
    assertThat(ListNode.toArray(result)).containsExactly(2);
  }
}
