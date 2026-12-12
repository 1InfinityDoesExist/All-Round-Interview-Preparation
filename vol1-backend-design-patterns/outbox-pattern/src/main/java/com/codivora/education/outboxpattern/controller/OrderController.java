package com.codivora.education.outboxpattern.controller;

import com.codivora.education.outboxpattern.dto.CreateOrderRequest;
import com.codivora.education.outboxpattern.dto.OrderResponse;
import com.codivora.education.outboxpattern.entity.Order;
import com.codivora.education.outboxpattern.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrderController {

  private final OrderService orderService;

  public OrderController(OrderService orderService) {
    this.orderService = orderService;
  }

  @PostMapping
  public ResponseEntity<OrderResponse> createOrder(@RequestBody CreateOrderRequest request) {
    Order order = orderService.createOrder(request);
    OrderResponse response =
        new OrderResponse(order.getId(), order.getCustomerId(), order.getAmount());
    return ResponseEntity.status(HttpStatus.CREATED).body(response);
  }
}
