package com.codivora.education.order.controller;

import com.codivora.education.order.dto.OrderResponse;
import com.codivora.education.order.dto.PlaceOrderRequest;
import com.codivora.education.order.service.OrderService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrderController {
  private final OrderService service;

  public OrderController(OrderService service) {
    this.service = service;
  }

  @PostMapping
  public OrderResponse place(@RequestBody PlaceOrderRequest request) {
    return service.place(request);
  }
}
