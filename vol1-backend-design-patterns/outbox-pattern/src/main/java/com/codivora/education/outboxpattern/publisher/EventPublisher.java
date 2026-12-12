package com.codivora.education.outboxpattern.publisher;

/**
 * Stands in for a real message broker client (a Kafka {@code KafkaTemplate}, a RabbitMQ {@code
 * RabbitTemplate}, ...). The Outbox pattern doesn't care which broker you use — only that
 * publishing happens *after* the local transaction has committed, driven by the relay, not by the
 * original request thread.
 */
public interface EventPublisher {

  void publish(String eventType, String payload);
}
