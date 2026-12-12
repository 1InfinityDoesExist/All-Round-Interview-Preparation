package com.codivora.education.jpaorder.controller;

import com.codivora.education.jpaorder.dto.CreateOrderRequest;
import com.codivora.education.jpaorder.dto.OrderResponse;
import com.codivora.education.jpaorder.service.CustomerOrderService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class CustomerOrderController {
  private final CustomerOrderService service;

  public CustomerOrderController(CustomerOrderService service) {
    this.service = service;
  }

  @PostMapping
  public OrderResponse create(@RequestBody CreateOrderRequest request) {
    return service.create(request);
  }

  @GetMapping("/{id}")
  public OrderResponse find(@PathVariable long id) {
    return service.find(id);
  }

  @DeleteMapping("/{orderId}/items/{itemId}")
  public OrderResponse removeItem(@PathVariable long orderId, @PathVariable long itemId) {
    return service.removeItem(orderId, itemId);
  }
}
