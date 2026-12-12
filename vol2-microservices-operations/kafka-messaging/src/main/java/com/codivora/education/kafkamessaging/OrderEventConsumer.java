package com.codivora.education.kafkamessaging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Component;

@Component
public class OrderEventConsumer {

  private static final Logger log = LoggerFactory.getLogger(OrderEventConsumer.class);

  @KafkaListener(topics = "orders", groupId = "order-group", concurrency = "3")
  public void listen(
      OrderCreatedEvent event,
      @Header(KafkaHeaders.RECEIVED_PARTITION) int partition,
      Acknowledgment ack) {
    try {
      log.info("Received -> {} from partition {}", event, partition);
      processOrder(event);
      ack.acknowledge(); // manual commit, only after successful processing
    } catch (Exception ex) {
      log.error("Failed to process order {}, will retry/DLQ", event.orderId(), ex);
      throw ex; // let the error handler / DLQ recoverer take over
    }
  }

  private void processOrder(OrderCreatedEvent event) {
    // business logic would go here
  }
}
