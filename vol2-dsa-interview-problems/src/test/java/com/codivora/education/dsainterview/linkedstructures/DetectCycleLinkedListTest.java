package com.codivora.education.dsainterview.linkedstructures;

import static org.assertj.core.api.Assertions.assertThat;

import com.codivora.education.dsainterview.support.ListNode;
import org.junit.jupiter.api.Test;

class DetectCycleLinkedListTest {

  private static ListNode cyclicList() {
    ListNode n1 = new ListNode(3);
    ListNode n2 = new ListNode(2);
    ListNode n3 = new ListNode(0);
    ListNode n4 = new ListNode(-4);
    n1.next = n2;
    n2.next = n3;
    n3.next = n4;
    n4.next = n2; // cycle back into the list
    return n1;
  }

  @Test
  void bruteForceDetectsACycle() {
    assertThat(DetectCycleLinkedList.hasCycleBrute(cyclicList())).isTrue();
  }

  @Test
  void floydsAlgorithmDetectsACycle() {
    assertThat(DetectCycleLinkedList.hasCycle(cyclicList())).isTrue();
  }

  @Test
  void acyclicListReportsNoCycle() {
    ListNode head = ListNode.of(1, 2, 3);
    assertThat(DetectCycleLinkedList.hasCycle(head)).isFalse();
    assertThat(DetectCycleLinkedList.hasCycleBrute(head)).isFalse();
  }

  @Test
  void emptyListReportsNoCycle() {
    assertThat(DetectCycleLinkedList.hasCycle(null)).isFalse();
  }
}
