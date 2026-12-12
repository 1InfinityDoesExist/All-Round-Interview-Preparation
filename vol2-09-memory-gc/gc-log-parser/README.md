# GC Log Parser

The API parses the unified JVM GC log form used in the PDF. It returns uptime, event description, memory before and after collection, reclaimed bytes, current capacity, and pause duration when present.

Run:

```bash
mvn spring-boot:run
```

`curl.sh` includes valid log lines with and without a duration and a malformed line that returns HTTP 400.
