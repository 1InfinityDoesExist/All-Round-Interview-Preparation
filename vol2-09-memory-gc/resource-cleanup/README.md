# Resource Cleanup

This project models a native resource with `AutoCloseable` and a `Cleaner` safety net. The deterministic endpoint uses try-with-resources and proves that use after close fails. The safety-net endpoint invokes the registered cleanup action explicitly so the result does not depend on GC timing.

Run:

```bash
mvn spring-boot:run
```

Run all scenarios with `./curl.sh`.
