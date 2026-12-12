package com.codivora.education.order.domain;

import java.math.BigDecimal;

public record LineItem(String product, int quantity, BigDecimal unitPrice) {
  public LineItem {
    if (quantity <= 0 || unitPrice.signum() <= 0) {
      throw new IllegalArgumentException("quantity and unit price must be positive");
    }
  }

  public BigDecimal total() {
    return unitPrice.multiply(BigDecimal.valueOf(quantity));
  }
}
