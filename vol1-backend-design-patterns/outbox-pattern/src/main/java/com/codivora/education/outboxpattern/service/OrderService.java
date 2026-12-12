package com.codivora.education.outboxpattern.service;

import com.codivora.education.outboxpattern.dto.CreateOrderRequest;
import com.codivora.education.outboxpattern.entity.Order;
import com.codivora.education.outboxpattern.entity.OutboxEvent;
import com.codivora.education.outboxpattern.repository.OrderRepository;
import com.codivora.education.outboxpattern.repository.OutboxEventRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderService {

  private final OrderRepository orderRepository;
  private final OutboxEventRepository outboxEventRepository;

  public OrderService(
      OrderRepository orderRepository, OutboxEventRepository outboxEventRepository) {
    this.orderRepository = orderRepository;
    this.outboxEventRepository = outboxEventRepository;
  }

  /**
   * The heart of the pattern: the business row and the outbox row are written in one local database
   * transaction. Either both are visible after this method returns, or neither is — there is never
   * a moment where the order exists without a matching "please publish this" record, because they
   * live in the same database and commit together. This does NOT make the eventual Kafka publish
   * part of this transaction; it only guarantees the *intention* to publish is durably recorded.
   */
  @Transactional
  public Order createOrder(CreateOrderRequest request) {
    Order order = orderRepository.save(new Order(request.customerId(), request.amount()));

    String payload =
        "{\"orderId\":%d,\"customerId\":\"%s\",\"amount\":%s}"
            .formatted(order.getId(), order.getCustomerId(), order.getAmount());
    outboxEventRepository.save(new OutboxEvent("OrderPlaced", payload));

    return order;
  }
}
