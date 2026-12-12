# ThreadLocal Cleanup

A single-thread executor guarantees thread reuse. The first path omits `remove`, so the next task sees stale request state. The corrected path removes the value in `finally`.

Run:

```bash
mvn spring-boot:run
```
