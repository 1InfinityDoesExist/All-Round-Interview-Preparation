# Reference Queue

The endpoint creates a weak reference registered with a queue, reads it, clears it, and enqueues it. Explicit clearing is used because forced garbage collection is not deterministic.

Run:

```bash
mvn spring-boot:run
```
