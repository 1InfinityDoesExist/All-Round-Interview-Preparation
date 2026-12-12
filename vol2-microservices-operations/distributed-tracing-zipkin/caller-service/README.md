# Distributed Tracing -- Caller Service

`GET /trace-demo` calls `downstream-service` via a Micrometer-Tracing-instrumented `RestTemplate`, plus a custom business-context span (`CallerService`) using `Tracer` directly, per the book's "adding business context to a trace" pattern. Trace/span headers propagate to `downstream-service` automatically.

**This module requires a local Zipkin collector on `localhost:9411` to actually see the assembled trace** -- e.g.:

```bash
docker run -d -p 9411:9411 openzipkin/zipkin
```

The code is correct and complete but was **verified by compilation only** (`mvn compile`), not by running it end-to-end -- this sandbox has no Zipkin collector available.

Run (after starting `downstream-service` on port 9977):

```bash
mvn spring-boot:run
```
