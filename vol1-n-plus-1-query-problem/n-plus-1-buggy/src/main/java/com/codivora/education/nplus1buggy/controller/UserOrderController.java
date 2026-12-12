package com.codivora.education.nplus1buggy.controller;

import com.codivora.education.nplus1buggy.dto.UserOrdersResponse;
import com.codivora.education.nplus1buggy.service.UserOrderService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserOrderController {
  private final UserOrderService service;

  public UserOrderController(UserOrderService service) {
    this.service = service;
  }

  @GetMapping("/users-with-orders")
  public List<UserOrdersResponse> usersWithOrders() {
    return service.getUsersWithOrders();
  }
}
