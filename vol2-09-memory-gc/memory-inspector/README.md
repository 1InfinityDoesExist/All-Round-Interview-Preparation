# Memory Inspector

This API reads JVM management beans to show heap and non-heap usage, individual memory pools, native buffer pools, loaded classes, and live threads. It also classifies where a named resource lives and what normally manages it.

Run:

```bash
mvn spring-boot:run
```

Successful and invalid-region requests are in `curl.sh`.
