package com.codivora.education.kafkamessaging;

import java.math.BigDecimal;
import java.util.concurrent.ThreadLocalRandom;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {

  private final OrderEventProducer producer;

  public OrderController(OrderEventProducer producer) {
    this.producer = producer;
  }

  @PostMapping("/orders/{customerId}")
  public String createOrder(@PathVariable Long customerId) {
    long orderId = ThreadLocalRandom.current().nextLong(1000, 9999);
    OrderCreatedEvent event = new OrderCreatedEvent(orderId, customerId, BigDecimal.valueOf(49.99));
    producer.sendMessage(event);
    return "Published " + event + " to topic 'orders'";
  }
}
