package com.codivora.education.dsainterview.arrays;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class ValidAnagramTest {

  @Test
  void bruteForceDetectsAnagram() {
    assertThat(ValidAnagram.isAnagramBrute("anagram", "nagaram")).isTrue();
  }

  @Test
  void countingDetectsAnagram() {
    assertThat(ValidAnagram.isAnagram("anagram", "nagaram")).isTrue();
  }

  @Test
  void nonAnagramSameLengthIsRejected() {
    assertThat(ValidAnagram.isAnagram("rat", "car")).isFalse();
    assertThat(ValidAnagram.isAnagramBrute("rat", "car")).isFalse();
  }

  @Test
  void differentLengthStringsAreNotAnagrams() {
    assertThat(ValidAnagram.isAnagram("a", "ab")).isFalse();
  }
}
