package com.codivora.education.dsainterview.linkedstructures;

import com.codivora.education.dsainterview.support.ListNode;

/** Chapter 5, Part 4, Problem 28: Remove Nth Node From End of List. */
public class RemoveNthNodeFromEndOfList {

  public static ListNode removeNthFromEndBrute(ListNode head, int n) {
    int length = 0;
    for (ListNode node = head; node != null; node = node.next) length++;

    ListNode dummy = new ListNode(0);
    dummy.next = head;
    ListNode curr = dummy;
    for (int i = 0; i < length - n; i++) {
      curr = curr.next;
    }
    curr.next = curr.next.next;
    return dummy.next;
  }

  public static ListNode removeNthFromEnd(ListNode head, int n) {
    ListNode dummy = new ListNode(0);
    dummy.next = head;
    ListNode first = dummy, second = dummy;

    for (int i = 0; i <= n; i++) {
      first = first.next;
    }
    while (first != null) {
      first = first.next;
      second = second.next;
    }
    second.next = second.next.next;
    return dummy.next;
  }
}
