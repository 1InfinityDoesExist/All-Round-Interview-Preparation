# Distributed Tracing -- Downstream Service

Instrumented with Micrometer Tracing (Brave bridge) + a Zipkin reporter. When called by `caller-service`, it automatically picks up the inbound trace context (W3C/B3 headers) from the instrumented `RestTemplate` call and reports a child span.

**This module requires a local Zipkin collector on `localhost:9411` to actually see traces** -- e.g.:

```bash
docker run -d -p 9411:9411 openzipkin/zipkin
```

The code is correct and complete but was **verified by compilation only** (`mvn compile`), not by running it end-to-end -- this sandbox has no Zipkin collector available. Without Zipkin running, the app still starts and serves requests fine; spans are just dropped when export fails.

Run:

```bash
mvn spring-boot:run
```
