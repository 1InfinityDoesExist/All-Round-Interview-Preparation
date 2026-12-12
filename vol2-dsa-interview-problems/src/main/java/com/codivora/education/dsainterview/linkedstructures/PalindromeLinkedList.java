package com.codivora.education.dsainterview.linkedstructures;

import com.codivora.education.dsainterview.support.ListNode;
import java.util.ArrayList;
import java.util.List;

/** Chapter 5, Part 4, Problem 27: Palindrome Linked List. */
public class PalindromeLinkedList {

  public static boolean isPalindromeBrute(ListNode head) {
    List<Integer> vals = new ArrayList<>();
    while (head != null) {
      vals.add(head.val);
      head = head.next;
    }
    int left = 0, right = vals.size() - 1;
    while (left < right) {
      if (!vals.get(left).equals(vals.get(right))) return false;
      left++;
      right--;
    }
    return true;
  }

  public static boolean isPalindrome(ListNode head) {
    if (head == null || head.next == null) return true;

    ListNode slow = head, fast = head;
    while (fast != null && fast.next != null) {
      slow = slow.next;
      fast = fast.next.next;
    }

    ListNode secondHalf = reverseList(slow);
    ListNode firstHalf = head;
    while (secondHalf != null) {
      if (firstHalf.val != secondHalf.val) return false;
      firstHalf = firstHalf.next;
      secondHalf = secondHalf.next;
    }
    return true;
  }

  private static ListNode reverseList(ListNode head) {
    ListNode prev = null;
    while (head != null) {
      ListNode next = head.next;
      head.next = prev;
      prev = head;
      head = next;
    }
    return prev;
  }
}
