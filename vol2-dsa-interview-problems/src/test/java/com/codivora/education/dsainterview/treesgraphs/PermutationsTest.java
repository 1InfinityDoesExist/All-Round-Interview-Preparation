package com.codivora.education.dsainterview.treesgraphs;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class PermutationsTest {

  @Test
  void returnsAllSixPermutationsOfThreeElements() {
    List<List<Integer>> result = Permutations.permute(new int[] {1, 2, 3});
    assertThat(result)
        .containsExactlyInAnyOrder(
            List.of(1, 2, 3),
            List.of(1, 3, 2),
            List.of(2, 1, 3),
            List.of(2, 3, 1),
            List.of(3, 1, 2),
            List.of(3, 2, 1));
  }

  @Test
  void singleElementArrayHasOnePermutation() {
    assertThat(Permutations.permute(new int[] {1})).containsExactly(List.of(1));
  }
}
