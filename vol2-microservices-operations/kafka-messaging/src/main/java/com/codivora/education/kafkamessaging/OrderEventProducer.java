package com.codivora.education.kafkamessaging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderEventProducer {

  private static final Logger log = LoggerFactory.getLogger(OrderEventProducer.class);

  private final KafkaTemplate<String, OrderCreatedEvent> kafkaTemplate;

  public OrderEventProducer(KafkaTemplate<String, OrderCreatedEvent> kafkaTemplate) {
    this.kafkaTemplate = kafkaTemplate;
  }

  public void sendMessage(OrderCreatedEvent event) {
    // key = order ID -> guarantees all events for the same order land on the
    // same partition, so per-order ordering is preserved.
    kafkaTemplate
        .send("orders", event.orderId().toString(), event)
        .whenComplete(
            (result, ex) -> {
              if (ex != null) {
                log.error("Failed to publish order event {}", event.orderId(), ex);
              } else {
                log.info(
                    "Published order {} to partition {}",
                    event.orderId(),
                    result.getRecordMetadata().partition());
              }
            });
  }
}
