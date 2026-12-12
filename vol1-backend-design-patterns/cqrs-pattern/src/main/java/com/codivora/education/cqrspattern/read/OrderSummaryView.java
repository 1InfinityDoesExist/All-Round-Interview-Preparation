package com.codivora.education.cqrspattern.read;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.math.BigDecimal;

/**
 * The READ side: a denormalized, precomputed view shaped for exactly how a client wants to display
 * it — a single {@code displayLine} string it can render with no further joins or formatting logic.
 * This table has nothing to do with normal form; it exists purely to make reads fast and simple.
 */
@Entity
public class OrderSummaryView {

  @Id private Long orderId;

  private String customerId;
  private BigDecimal amount;
  private String displayLine;

  protected OrderSummaryView() {
    // JPA
  }

  public OrderSummaryView(Long orderId, String customerId, BigDecimal amount, String displayLine) {
    this.orderId = orderId;
    this.customerId = customerId;
    this.amount = amount;
    this.displayLine = displayLine;
  }

  public Long getOrderId() {
    return orderId;
  }

  public String getCustomerId() {
    return customerId;
  }

  public BigDecimal getAmount() {
    return amount;
  }

  public String getDisplayLine() {
    return displayLine;
  }
}
