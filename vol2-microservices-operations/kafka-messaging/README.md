# Kafka Messaging

A real `KafkaTemplate`/`@KafkaListener` producer-consumer pair for an `orders` topic (3 partitions, key = order ID for per-order ordering), with manual ack and a dead-letter recoverer for poison messages.

**This module requires a local Kafka broker on `localhost:9092` to actually run** -- e.g.:

```bash
docker run -p 9092:9092 apache/kafka
```

The code is correct and complete but was **verified by compilation only** (`mvn compile`), not by running it end-to-end -- this sandbox has no Kafka broker available.

Run (once a broker is up):

```bash
mvn spring-boot:run
```
