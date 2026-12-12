package com.codivora.education.dsainterview.linkedstructures;

import static org.assertj.core.api.Assertions.assertThat;

import com.codivora.education.dsainterview.support.ListNode;
import org.junit.jupiter.api.Test;

class ReverseLinkedListTest {

  @Test
  void reversesAMultiNodeList() {
    ListNode head = ListNode.of(1, 2, 3, 4, 5);
    ListNode reversed = ReverseLinkedList.reverseList(head);
    assertThat(ListNode.toArray(reversed)).containsExactly(5, 4, 3, 2, 1);
  }

  @Test
  void singleNodeListReversesToItself() {
    ListNode head = ListNode.of(1);
    ListNode reversed = ReverseLinkedList.reverseList(head);
    assertThat(ListNode.toArray(reversed)).containsExactly(1);
  }

  @Test
  void emptyListReversesToNull() {
    assertThat(ReverseLinkedList.reverseList(null)).isNull();
  }
}
