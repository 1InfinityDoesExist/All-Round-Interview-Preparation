package com.codivora.education.dsainterview.treesgraphs;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class SubsetsTest {

  @Test
  void returnsEveryPossibleSubsetIncludingEmptyAndFull() {
    List<List<Integer>> result = Subsets.subsets(new int[] {1, 2, 3});
    assertThat(result)
        .containsExactlyInAnyOrder(
            List.of(),
            List.of(1),
            List.of(1, 2),
            List.of(1, 2, 3),
            List.of(1, 3),
            List.of(2),
            List.of(2, 3),
            List.of(3));
  }

  @Test
  void emptyInputYieldsOnlyTheEmptySubset() {
    assertThat(Subsets.subsets(new int[] {})).containsExactly(List.of());
  }
}
