package com.codivora.education.dsainterview.arrays;

/** Chapter 5, Part 2, Problem 2: Best Time to Buy and Sell Stock. */
public class BestTimeToBuyAndSellStock {

  public static int maxProfitBrute(int[] prices) {
    int maxProfit = 0;
    for (int i = 0; i < prices.length; i++) {
      for (int j = i + 1; j < prices.length; j++) {
        maxProfit = Math.max(maxProfit, prices[j] - prices[i]);
      }
    }
    return maxProfit;
  }

  public static int maxProfit(int[] prices) {
    int minPrice = Integer.MAX_VALUE;
    int maxProfit = 0;
    for (int price : prices) {
      minPrice = Math.min(minPrice, price);
      maxProfit = Math.max(maxProfit, price - minPrice);
    }
    return maxProfit;
  }
}
