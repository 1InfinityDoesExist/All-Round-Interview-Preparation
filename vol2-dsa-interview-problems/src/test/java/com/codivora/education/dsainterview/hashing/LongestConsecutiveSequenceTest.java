package com.codivora.education.dsainterview.hashing;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class LongestConsecutiveSequenceTest {

  @Test
  void bruteForceFindsLongestConsecutiveRun() {
    assertThat(LongestConsecutiveSequence.longestConsecutiveBrute(new int[] {100, 4, 200, 1, 3, 2}))
        .isEqualTo(4);
  }

  @Test
  void hashSetApproachFindsLongestConsecutiveRun() {
    assertThat(LongestConsecutiveSequence.longestConsecutive(new int[] {100, 4, 200, 1, 3, 2}))
        .isEqualTo(4);
  }

  @Test
  void emptyArrayHasZeroLengthStreak() {
    assertThat(LongestConsecutiveSequence.longestConsecutive(new int[] {})).isZero();
    assertThat(LongestConsecutiveSequence.longestConsecutiveBrute(new int[] {})).isZero();
  }

  @Test
  void duplicatesDoNotInflateTheStreak() {
    assertThat(LongestConsecutiveSequence.longestConsecutive(new int[] {1, 2, 2, 3})).isEqualTo(3);
  }
}
