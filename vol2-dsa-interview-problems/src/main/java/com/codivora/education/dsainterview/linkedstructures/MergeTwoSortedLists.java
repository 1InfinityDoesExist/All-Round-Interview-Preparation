package com.codivora.education.dsainterview.linkedstructures;

import com.codivora.education.dsainterview.support.ListNode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Chapter 5, Part 4, Problem 26: Merge Two Sorted Lists. */
public class MergeTwoSortedLists {

  public static ListNode mergeTwoListsBrute(ListNode l1, ListNode l2) {
    List<Integer> vals = new ArrayList<>();
    while (l1 != null) {
      vals.add(l1.val);
      l1 = l1.next;
    }
    while (l2 != null) {
      vals.add(l2.val);
      l2 = l2.next;
    }
    Collections.sort(vals);

    ListNode dummy = new ListNode(-1);
    ListNode curr = dummy;
    for (int v : vals) {
      curr.next = new ListNode(v);
      curr = curr.next;
    }
    return dummy.next;
  }

  public static ListNode mergeTwoLists(ListNode l1, ListNode l2) {
    ListNode dummy = new ListNode(-1);
    ListNode curr = dummy;

    while (l1 != null && l2 != null) {
      if (l1.val < l2.val) {
        curr.next = l1;
        l1 = l1.next;
      } else {
        curr.next = l2;
        l2 = l2.next;
      }
      curr = curr.next;
    }
    curr.next = (l1 != null) ? l1 : l2;
    return dummy.next;
  }
}
