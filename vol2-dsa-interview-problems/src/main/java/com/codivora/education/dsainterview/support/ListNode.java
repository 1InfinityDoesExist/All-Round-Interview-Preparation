package com.codivora.education.dsainterview.support;

/**
 * Standard singly linked list node definition, as given at the start of Part 4 ("Stacks, Queues &
 * Linked Lists") of Chapter 5, DSA & Coding Interview Mastery.
 */
public class ListNode {
  public int val;
  public ListNode next;

  public ListNode(int val) {
    this.val = val;
  }

  public ListNode(int val, ListNode next) {
    this.val = val;
    this.next = next;
  }

  /** Convenience factory used by tests to build a linked list from an array of values. */
  public static ListNode of(int... values) {
    ListNode dummy = new ListNode(0);
    ListNode curr = dummy;
    for (int v : values) {
      curr.next = new ListNode(v);
      curr = curr.next;
    }
    return dummy.next;
  }

  /** Convenience helper used by tests to compare list contents against an expected array. */
  public static int[] toArray(ListNode head) {
    java.util.List<Integer> vals = new java.util.ArrayList<>();
    while (head != null) {
      vals.add(head.val);
      head = head.next;
    }
    int[] res = new int[vals.size()];
    for (int i = 0; i < res.length; i++) res[i] = vals.get(i);
    return res;
  }
}
