package com.codivora.education.dsainterview.dynamicprogramming;

/** Chapter 5, Part 6, Problem 47: Gas Station (Greedy). */
public class GasStation {

  public static int canCompleteCircuit(int[] gas, int[] cost) {
    int total = 0, curr = 0, start = 0;

    for (int i = 0; i < gas.length; i++) {
      int diff = gas[i] - cost[i];
      total += diff;
      curr += diff;
      if (curr < 0) {
        start = i + 1;
        curr = 0;
      }
    }
    return total < 0 ? -1 : start;
  }
}
