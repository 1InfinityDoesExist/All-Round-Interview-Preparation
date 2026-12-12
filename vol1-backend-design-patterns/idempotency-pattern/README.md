# Idempotency Pattern

`PaymentController` requires an `Idempotency-Key` header on every charge request. `PaymentService.charge`
looks the key up in `IdempotencyRecordRepository`; if it's already there, it returns the *original*
payment (`replayed=true`) instead of charging again. The lookup and the insert of a new record both
happen inside the same `@Transactional` method as the actual charge — closing the race where a crash
between "checked" and "recorded" would otherwise let a retried request slip through and double-charge.

Run:

```bash
mvn spring-boot:run
```
