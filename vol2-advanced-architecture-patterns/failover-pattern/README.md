# Failover Pattern

Two beans implement `PrimaryBackupService`: `PrimaryService` (normally serves every request) and
`SecondaryService` (an always-available standby). `FailoverRouter.route()` is the mechanism itself —
it calls the primary first, and only if that throws does it catch the failure, log a `[failover]`
warning, and fall through to the secondary. `POST /admin/simulate-failure/{true|false}` flips an
`AtomicBoolean` on `PrimaryService` that makes it throw `PrimaryUnavailableException`, standing in
for "the primary's health check started failing" without needing a second process or a real load
balancer in front of this module.

`GET /service` is the main, client-facing endpoint — it never changes shape or URL regardless of
which instance actually served it; `servedBy` in the response (and the router's log line) is only
there so this demo can prove the failover happened.

Run:

```bash
mvn spring-boot:run
```
