# RabbitMQ Messaging

A real `RabbitTemplate`/`@RabbitListener` producer-consumer pair using a Direct exchange (`order.exchange`) bound to a durable queue (`order.queue`) with routing key `order.created`, manual acknowledgment, and a dead-letter-exchange argument for poison messages.

**This module requires a local RabbitMQ broker on `localhost:5672` to actually run** -- e.g.:

```bash
docker run -p 5672:5672 -p 15672:15672 rabbitmq:3-management
```

The code is correct and complete but was **verified by compilation only** (`mvn compile`), not by running it end-to-end -- this sandbox has no RabbitMQ broker available.

Run (once RabbitMQ is up):

```bash
mvn spring-boot:run
```
