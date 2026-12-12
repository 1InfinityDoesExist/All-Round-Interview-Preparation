package com.codivora.education.dsainterview.linkedstructures;

import static org.assertj.core.api.Assertions.assertThat;

import com.codivora.education.dsainterview.support.ListNode;
import org.junit.jupiter.api.Test;

class MergeTwoSortedListsTest {

  @Test
  void bruteForceMergesTwoSortedLists() {
    ListNode merged =
        MergeTwoSortedLists.mergeTwoListsBrute(ListNode.of(1, 2, 4), ListNode.of(1, 3, 4));
    assertThat(ListNode.toArray(merged)).containsExactly(1, 1, 2, 3, 4, 4);
  }

  @Test
  void twoPointerMergesTwoSortedLists() {
    ListNode merged = MergeTwoSortedLists.mergeTwoLists(ListNode.of(1, 2, 4), ListNode.of(1, 3, 4));
    assertThat(ListNode.toArray(merged)).containsExactly(1, 1, 2, 3, 4, 4);
  }

  @Test
  void oneEmptyListReturnsTheOtherList() {
    ListNode merged = MergeTwoSortedLists.mergeTwoLists(null, ListNode.of(0));
    assertThat(ListNode.toArray(merged)).containsExactly(0);
  }

  @Test
  void bothEmptyListsReturnEmptyList() {
    assertThat(MergeTwoSortedLists.mergeTwoLists(null, null)).isNull();
  }
}
