# Circuit Breaker (Resilience4j)

`InventoryService.checkInventory` is wrapped with `@CircuitBreaker(name = "inventoryService", fallbackMethod = "fallback")`. The simulated downstream call fails on every 3rd invocation, or on demand via `?fail=true`. The breaker uses a small `sliding-window-size=4` / `minimum-number-of-calls=4` / `failure-rate-threshold=50` so it can be tripped OPEN with only a handful of curl calls (production windows are usually much larger). `GET /circuit-state` exposes the live CLOSED/OPEN/HALF_OPEN state for direct verification.

Run:

```bash
mvn spring-boot:run
```
