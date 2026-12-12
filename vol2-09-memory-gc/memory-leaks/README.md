# Memory Leak Patterns

Garbage collection only removes unreachable objects. This application safely demonstrates two objects that stay reachable:

- a payload retained by a static repository;
- a subscriber retained by an event publisher.

Matching delete operations show the fix. Payloads are limited to 256 KiB so the example cannot casually exhaust the server.

Run:

```bash
mvn spring-boot:run
```

Use `curl.sh` to retain, inspect, release, and validate an oversized failure.
