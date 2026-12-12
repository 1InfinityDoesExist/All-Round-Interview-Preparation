package com.codivora.education.orderservice;

import com.codivora.education.orderservice.client.UserClient;
import com.codivora.education.orderservice.dto.OrderResponse;
import com.codivora.education.orderservice.dto.User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {

  private final UserClient userClient;

  public OrderController(UserClient userClient) {
    this.userClient = userClient;
  }

  /**
   * Fetches the placing customer from user-service via the real Feign client before building the
   * order response -- proves the HTTP round trip works.
   */
  @GetMapping("/orders/{userId}")
  public OrderResponse placeOrder(@PathVariable Long userId) {
    User user = userClient.getUserById(userId);
    long orderId = 1000L + userId;
    return new OrderResponse(orderId, user, "CREATED");
  }
}
