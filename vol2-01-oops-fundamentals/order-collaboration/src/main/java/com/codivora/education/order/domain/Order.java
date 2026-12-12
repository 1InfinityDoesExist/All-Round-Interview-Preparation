package com.codivora.education.order.domain;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public final class Order {
  private final String id = UUID.randomUUID().toString();
  private final Customer customer;
  private final List<LineItem> items = new ArrayList<>();
  private OrderStatus status = OrderStatus.CREATED;

  public Order(Customer customer) {
    this.customer = customer;
  }

  public void addItem(LineItem item) {
    if (status != OrderStatus.CREATED) {
      throw new IllegalStateException("paid orders cannot be changed");
    }
    items.add(item);
  }

  public BigDecimal total() {
    return items.stream().map(LineItem::total).reduce(BigDecimal.ZERO, BigDecimal::add);
  }

  public void markPaid() {
    if (items.isEmpty()) {
      throw new IllegalStateException("an empty order cannot be paid");
    }
    status = OrderStatus.PAID;
  }

  public String getId() {
    return id;
  }

  public Customer getCustomer() {
    return customer;
  }

  public List<LineItem> getItems() {
    return List.copyOf(items);
  }

  public OrderStatus getStatus() {
    return status;
  }
}
