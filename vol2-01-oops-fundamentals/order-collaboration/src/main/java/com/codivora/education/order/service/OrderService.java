package com.codivora.education.order.service;

import com.codivora.education.order.domain.Customer;
import com.codivora.education.order.domain.Order;
import com.codivora.education.order.dto.OrderResponse;
import com.codivora.education.order.dto.PlaceOrderRequest;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
  private final PaymentService paymentService;

  public OrderService(PaymentService paymentService) {
    this.paymentService = paymentService;
  }

  public OrderResponse place(PlaceOrderRequest request) {
    Order order = new Order(new Customer(request.customerId(), request.customerName()));
    request.items().forEach(order::addItem);
    String paymentId = paymentService.charge(order.total());
    order.markPaid();
    return OrderResponse.from(order, paymentId);
  }
}
