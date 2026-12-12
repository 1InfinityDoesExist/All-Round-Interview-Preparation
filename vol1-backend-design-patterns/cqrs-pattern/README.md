# CQRS Pattern

Two separate models: `OrderWriteModel` (the `write` package — normalized, where a real system would hang
validation and business rules) and `OrderSummaryView` (the `read` package — denormalized, with a
precomputed `displayLine` a client can render with zero extra work). `OrderCommandController` writes
through the write model; `OrderQueryController` reads only from the read model — they never share a
repository. `OrderProjector` is what turns one into the other; here it runs synchronously right after the
write purely so this module needs no message broker, but the pattern is the same one production systems
implement with an async event (Kafka, an Outbox relay, CDC) — see the `outbox-pattern` module for exactly
that mechanism.

Run:

```bash
mvn spring-boot:run
```
