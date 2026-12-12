package com.codivora.education.dsainterview.linkedstructures;

import static org.assertj.core.api.Assertions.assertThat;

import com.codivora.education.dsainterview.support.ListNode;
import org.junit.jupiter.api.Test;

class PalindromeLinkedListTest {

  @Test
  void bruteForceDetectsAPalindromicList() {
    assertThat(PalindromeLinkedList.isPalindromeBrute(ListNode.of(1, 2, 2, 1))).isTrue();
  }

  @Test
  void middleFindAndReverseDetectsAPalindromicList() {
    assertThat(PalindromeLinkedList.isPalindrome(ListNode.of(1, 2, 2, 1))).isTrue();
  }

  @Test
  void nonPalindromicListIsRejected() {
    assertThat(PalindromeLinkedList.isPalindrome(ListNode.of(1, 2))).isFalse();
    assertThat(PalindromeLinkedList.isPalindromeBrute(ListNode.of(1, 2))).isFalse();
  }

  @Test
  void singleNodeListIsAlwaysAPalindrome() {
    assertThat(PalindromeLinkedList.isPalindrome(ListNode.of(1))).isTrue();
  }

  @Test
  void emptyListIsAlwaysAPalindrome() {
    assertThat(PalindromeLinkedList.isPalindrome(null)).isTrue();
  }
}
