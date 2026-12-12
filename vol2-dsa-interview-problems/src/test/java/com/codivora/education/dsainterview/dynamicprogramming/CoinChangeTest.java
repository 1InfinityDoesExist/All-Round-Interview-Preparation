package com.codivora.education.dsainterview.dynamicprogramming;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class CoinChangeTest {

  @Test
  void memoizedTopDownFindsFewestCoins() {
    int[] coins = {1, 2, 5};
    assertThat(CoinChange.coinChangeMemo(coins, 11, new Integer[12])).isEqualTo(3);
  }

  @Test
  void bottomUpFindsFewestCoins() {
    assertThat(CoinChange.coinChange(new int[] {1, 2, 5}, 11)).isEqualTo(3);
  }

  @Test
  void impossibleAmountReturnsNegativeOne() {
    assertThat(CoinChange.coinChange(new int[] {2}, 3)).isEqualTo(-1);
  }

  @Test
  void zeroAmountNeedsZeroCoins() {
    assertThat(CoinChange.coinChange(new int[] {1}, 0)).isZero();
  }
}
