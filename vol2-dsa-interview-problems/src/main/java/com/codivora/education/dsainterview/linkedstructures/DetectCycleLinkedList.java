package com.codivora.education.dsainterview.linkedstructures;

import com.codivora.education.dsainterview.support.ListNode;
import java.util.HashSet;
import java.util.Set;

/** Chapter 5, Part 4, Problem 25: Detect Cycle in Linked List (Floyd's Algorithm). */
public class DetectCycleLinkedList {

  public static boolean hasCycleBrute(ListNode head) {
    Set<ListNode> visited = new HashSet<>();
    while (head != null) {
      if (visited.contains(head)) return true;
      visited.add(head);
      head = head.next;
    }
    return false;
  }

  public static boolean hasCycle(ListNode head) {
    ListNode slow = head, fast = head;
    while (fast != null && fast.next != null) {
      slow = slow.next;
      fast = fast.next.next;
      if (slow == fast) return true;
    }
    return false;
  }
}
