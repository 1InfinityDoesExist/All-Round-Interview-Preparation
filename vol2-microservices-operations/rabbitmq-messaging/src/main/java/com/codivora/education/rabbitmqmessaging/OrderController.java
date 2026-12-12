package com.codivora.education.rabbitmqmessaging;

import java.math.BigDecimal;
import java.util.concurrent.ThreadLocalRandom;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {

  private final OrderEventPublisher publisher;

  public OrderController(OrderEventPublisher publisher) {
    this.publisher = publisher;
  }

  @PostMapping("/orders/{customerId}")
  public String createOrder(@PathVariable Long customerId) {
    long orderId = ThreadLocalRandom.current().nextLong(1000, 9999);
    OrderCreatedEvent event = new OrderCreatedEvent(orderId, customerId, BigDecimal.valueOf(29.99));
    publisher.publishOrderCreated(event);
    return "Published " + event + " to exchange '" + RabbitConfig.EXCHANGE + "'";
  }
}
