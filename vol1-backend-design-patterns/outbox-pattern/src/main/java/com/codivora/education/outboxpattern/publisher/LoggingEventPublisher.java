package com.codivora.education.outboxpattern.publisher;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/**
 * A stand-in broker: logs instead of shipping bytes to Kafka. Swap this out for a real {@code
 * KafkaTemplate}-backed implementation and nothing else in this module changes — that's the point
 * of the {@link EventPublisher} seam.
 */
@Component
public class LoggingEventPublisher implements EventPublisher {

  private static final Logger log = LoggerFactory.getLogger(LoggingEventPublisher.class);

  @Override
  public void publish(String eventType, String payload) {
    log.info("[broker] published {} -> {}", eventType, payload);
  }
}
