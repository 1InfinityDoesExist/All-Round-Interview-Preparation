# Reference Strengths

The demo creates strong, soft, weak, and phantom references and reports their observable contracts. Explicit `clear()` and `enqueue()` calls make the teaching result deterministic; `System.gc()` is intentionally absent because it is only a hint.

Run:

```bash
mvn spring-boot:run
```

Use `curl.sh` for the quartet demo, each supported reference type, and an unsupported type that returns HTTP 400.
