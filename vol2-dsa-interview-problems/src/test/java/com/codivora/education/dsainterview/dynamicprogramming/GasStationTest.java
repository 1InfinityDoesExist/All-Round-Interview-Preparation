package com.codivora.education.dsainterview.dynamicprogramming;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class GasStationTest {

  @Test
  void findsTheStartingStationThatCompletesTheCircuit() {
    int[] gas = {1, 2, 3, 4, 5};
    int[] cost = {3, 4, 5, 1, 2};
    assertThat(GasStation.canCompleteCircuit(gas, cost)).isEqualTo(3);
  }

  @Test
  void insufficientTotalGasReturnsNegativeOne() {
    int[] gas = {2, 3, 4};
    int[] cost = {3, 4, 3};
    assertThat(GasStation.canCompleteCircuit(gas, cost)).isEqualTo(-1);
  }
}
