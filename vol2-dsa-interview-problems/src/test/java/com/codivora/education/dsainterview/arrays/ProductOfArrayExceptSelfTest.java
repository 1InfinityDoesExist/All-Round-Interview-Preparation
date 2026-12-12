package com.codivora.education.dsainterview.arrays;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class ProductOfArrayExceptSelfTest {

  @Test
  void bruteForceComputesProductsExceptSelf() {
    assertThat(ProductOfArrayExceptSelf.productExceptSelfBrute(new int[] {1, 2, 3, 4}))
        .containsExactly(24, 12, 8, 6);
  }

  @Test
  void prefixSuffixSweepComputesProductsExceptSelf() {
    assertThat(ProductOfArrayExceptSelf.productExceptSelf(new int[] {1, 2, 3, 4}))
        .containsExactly(24, 12, 8, 6);
  }

  @Test
  void arrayContainingZeroIsHandledCorrectly() {
    int[] nums = {-1, 1, 0, -3, 3};
    assertThat(ProductOfArrayExceptSelf.productExceptSelf(nums)).containsExactly(0, 0, 9, 0, 0);
    assertThat(ProductOfArrayExceptSelf.productExceptSelfBrute(nums))
        .containsExactly(0, 0, 9, 0, 0);
  }
}
