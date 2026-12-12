package com.codivora.education.dsainterview.linkedstructures;

import com.codivora.education.dsainterview.support.ListNode;

/** Chapter 5, Part 4, Problem 24: Reverse a Linked List. */
public class ReverseLinkedList {

  public static ListNode reverseList(ListNode head) {
    ListNode prev = null;
    while (head != null) {
      ListNode nextNode = head.next;
      head.next = prev;
      prev = head;
      head = nextNode;
    }
    return prev;
  }
}
