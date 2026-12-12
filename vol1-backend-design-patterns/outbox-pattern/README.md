# Outbox Pattern

`OrderService.createOrder` writes the `Order` row and an `OutboxEvent` row in one `@Transactional`
method — both commit, or neither does. A separate `@Scheduled` `OutboxRelay` polls for unpublished
events every 2 seconds and hands them to an `EventPublisher` (here, a logger standing in for a real
Kafka/RabbitMQ client). The relay update (`event.markPublished()`) is itself transactional, so a crash
mid-relay just means the same event gets published again next tick — the relay must be, and is,
tolerant of at-least-once delivery (see the Idempotency module for the consumer-side half of that story).

Run:

```bash
mvn spring-boot:run
```
