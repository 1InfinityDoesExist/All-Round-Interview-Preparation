# Backend Design Patterns

Runnable companion code for *The Backend Engineer's Field Guide* (Chapter 3 — Five Essential Backend
Design Patterns). Each module is a small, self-contained Spring Boot app (H2 in-memory database, no
external infrastructure required) that makes one pattern's mechanics visible end-to-end.

| Project | Port | Demonstrates |
| --- | ---: | --- |
| `outbox-pattern` | 9911 | Writing a business row and an outbox event in one transaction, then a scheduled relay that publishes them |
| `saga-pattern` | 9912 | A Saga orchestrator running local steps in sequence, with compensating transactions on failure |
| `cache-aside-pattern` | 9913 | Explicit check-cache-first / fall-through-to-DB / populate-cache logic (no `@Cacheable` magic) |
| `idempotency-pattern` | 9914 | An `Idempotency-Key` header deduplicating a payment request so retries don't double-charge |
| `cqrs-pattern` | 9915 | Separate write model and read model, kept in sync by an explicit projector |

Build everything with `mvn clean verify`. Each module has its own README and executable `curl.sh` —
start one with `mvn spring-boot:run` (run from inside that module's directory) and then run its `curl.sh`
in another terminal to see the pattern in action.

None of these modules talk to a real Kafka, Redis, or external payment gateway — that would require
infrastructure this repo doesn't assume you have running. Instead, each one substitutes an honest,
clearly-labeled in-process stand-in (a `@Scheduled` poller instead of Debezium/CDC, a
`ConcurrentHashMap`-backed cache instead of Redis, a synchronous projector instead of an async
event consumer) so the *pattern* — the part that's actually being taught — is real and correct, while
the infrastructure around it stays runnable on a laptop with zero setup.
