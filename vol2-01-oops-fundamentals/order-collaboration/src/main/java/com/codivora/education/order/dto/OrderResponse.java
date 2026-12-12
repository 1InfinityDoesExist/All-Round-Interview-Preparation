package com.codivora.education.order.dto;

import com.codivora.education.order.domain.LineItem;
import com.codivora.education.order.domain.Order;
import com.codivora.education.order.domain.OrderStatus;
import java.math.BigDecimal;
import java.util.List;

public record OrderResponse(
    String orderId,
    String customer,
    List<LineItem> items,
    BigDecimal total,
    OrderStatus status,
    String paymentId) {
  public static OrderResponse from(Order order, String paymentId) {
    return new OrderResponse(
        order.getId(),
        order.getCustomer().name(),
        order.getItems(),
        order.total(),
        order.getStatus(),
        paymentId);
  }
}
