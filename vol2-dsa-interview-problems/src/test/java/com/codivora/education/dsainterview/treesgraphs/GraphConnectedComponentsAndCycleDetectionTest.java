package com.codivora.education.dsainterview.treesgraphs;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

class GraphConnectedComponentsAndCycleDetectionTest {

  @Test
  void unionFindCountsConnectedComponents() {
    int components =
        GraphConnectedComponentsAndCycleDetection.countComponents(
            5, new int[][] {{0, 1}, {1, 2}, {3, 4}});
    assertThat(components).isEqualTo(2);
  }

  @Test
  void fullyConnectedGraphIsOneComponent() {
    int components =
        GraphConnectedComponentsAndCycleDetection.countComponents(
            4, new int[][] {{0, 1}, {1, 2}, {2, 3}});
    assertThat(components).isEqualTo(1);
  }

  @Test
  void threeColorDfsDetectsADirectedCycle() {
    Map<Integer, List<Integer>> adj =
        Map.of(
            0, List.of(1),
            1, List.of(2),
            2, List.of(0));
    assertThat(GraphConnectedComponentsAndCycleDetection.hasCycle(adj, 3)).isTrue();
  }

  @Test
  void dagHasNoCycle() {
    Map<Integer, List<Integer>> adj =
        Map.of(
            0, List.of(1),
            1, List.of(2));
    assertThat(GraphConnectedComponentsAndCycleDetection.hasCycle(adj, 3)).isFalse();
  }
}
