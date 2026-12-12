package com.codivora.education.sagachoreography.service;

import java.math.BigDecimal;

/**
 * Plain in-memory record of an order's own view of itself. Each choreography participant only ever
 * touches the fields it owns; nothing outside {@code OrderService} mutates this.
 */
public class Order {

  private final String orderId;
  private final BigDecimal amount;
  private volatile OrderStatus status;

  public Order(String orderId, BigDecimal amount, OrderStatus status) {
    this.orderId = orderId;
    this.amount = amount;
    this.status = status;
  }

  public String getOrderId() {
    return orderId;
  }

  public BigDecimal getAmount() {
    return amount;
  }

  public OrderStatus getStatus() {
    return status;
  }

  public void setStatus(OrderStatus status) {
    this.status = status;
  }
}
