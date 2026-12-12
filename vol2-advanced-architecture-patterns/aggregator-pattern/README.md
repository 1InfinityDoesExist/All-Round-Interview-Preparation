# Aggregator Pattern

`GET /dashboard/{userId}` calls three independent "downstream services" —
`UserProfileService` (150ms simulated latency), `OrderHistoryService` (100ms), and
`RecommendationService` (80ms) — and combines their results into one `DashboardResponse`.
To keep this a single runnable module, the three "services" are plain `@Service` beans
with an artificial `Thread.sleep` standing in for a real network call, rather than three
separate deployed processes; the pattern being demonstrated (parallel fan-out + merge)
doesn't care whether the downstream call crosses a network or not.

`DashboardAggregatorService.buildDashboard` fires all three with `CompletableFuture.supplyAsync`
on a dedicated `aggregatorExecutor` thread pool (kept separate from the default
`ForkJoinPool.commonPool()`), then waits on `CompletableFuture.allOf(...).join()` before
assembling the response. The response includes both `totalElapsedMillis` (the real
wall-clock time this request took) and `sumOfIndividualLatenciesMillis` (what it would
have taken had the three calls run one after another) so the parallel-vs-sequential proof
is visible directly in the JSON, not just in the log line the service also emits.

Run:

```bash
mvn spring-boot:run
```
