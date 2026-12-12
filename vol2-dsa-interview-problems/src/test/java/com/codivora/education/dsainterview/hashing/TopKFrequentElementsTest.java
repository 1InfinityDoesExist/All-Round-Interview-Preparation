package com.codivora.education.dsainterview.hashing;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class TopKFrequentElementsTest {

  @Test
  void bruteForceFindsTopKFrequentElements() {
    int[] result = TopKFrequentElements.topKFrequentBrute(new int[] {1, 1, 1, 2, 2, 3}, 2);
    assertThat(result).containsExactlyInAnyOrder(1, 2);
  }

  @Test
  void minHeapFindsTopKFrequentElements() {
    int[] result = TopKFrequentElements.topKFrequent(new int[] {1, 1, 1, 2, 2, 3}, 2);
    assertThat(result).containsExactlyInAnyOrder(1, 2);
  }

  @Test
  void kEqualToDistinctCountReturnsAllElements() {
    int[] result = TopKFrequentElements.topKFrequent(new int[] {1, 2, 3}, 3);
    assertThat(result).containsExactlyInAnyOrder(1, 2, 3);
  }
}
