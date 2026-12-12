package com.codivora.education.dsainterview.arrays;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class BestTimeToBuyAndSellStockTest {

  @Test
  void bruteForceFindsMaxProfit() {
    assertThat(BestTimeToBuyAndSellStock.maxProfitBrute(new int[] {7, 1, 5, 3, 6, 4})).isEqualTo(5);
  }

  @Test
  void optimizedFindsMaxProfit() {
    assertThat(BestTimeToBuyAndSellStock.maxProfit(new int[] {7, 1, 5, 3, 6, 4})).isEqualTo(5);
  }

  @Test
  void decreasingPricesYieldZeroProfit() {
    int[] prices = {7, 6, 4, 3, 1};
    assertThat(BestTimeToBuyAndSellStock.maxProfit(prices)).isZero();
    assertThat(BestTimeToBuyAndSellStock.maxProfitBrute(prices)).isZero();
  }

  @Test
  void singlePriceYieldsZeroProfit() {
    assertThat(BestTimeToBuyAndSellStock.maxProfit(new int[] {5})).isZero();
  }
}
