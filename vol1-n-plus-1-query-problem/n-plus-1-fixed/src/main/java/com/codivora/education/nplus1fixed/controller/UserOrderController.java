package com.codivora.education.nplus1fixed.controller;

import com.codivora.education.nplus1fixed.dto.UserOrdersResponse;
import com.codivora.education.nplus1fixed.service.UserOrderService;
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
