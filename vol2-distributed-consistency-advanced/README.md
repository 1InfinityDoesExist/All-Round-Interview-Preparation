# Distributed Consistency, Advanced

Runnable companion code for *The Backend Engineer's Field Guide, Volume 2* (Chapter 3,
"Distributed Data Consistency Masterclass"), covering the deeper half of two patterns Volume 1
introduced at a basic level: **Event Sourcing + Snapshots** (CQRS's write side taken further —
events as source of truth, current state derived, with a real performance optimization) and
**Saga Choreography** (the decentralized, event-driven counterpart to the orchestration saga
already in this repo).

| Project | Port | Demonstrates |
| --- | ---: | --- |
| `event-sourcing-snapshots` | 9991 | A bank `Account` with no `current_balance` column anywhere — only an append-only `account_event` table. `GET /balance` proves correctness by full replay; `GET /balance-fast` proves the snapshot optimization by replaying only events after the latest `account_snapshot`, and both always agree |
| `saga-choreography` | 9992 | The same checkout saga as the sibling `saga-pattern` orchestration module, reimplemented with zero central coordinator — 4 `@Component` services reacting only via `ApplicationEventPublisher`/`@EventListener`, compared directly against orchestration in its README |

Build everything with `mvn clean verify`. Each module has its own README and executable
`curl.sh` — start one with `mvn spring-boot:run` (run from inside that module's directory)
and then run its `curl.sh` in another terminal to see the pattern in action.

## How these two modules fit together

Both trace back to the same chapter section (§4, "CQRS → Event Sourcing → Snapshots") and the
section right after it on coordination styles (§6, "Choreography vs Orchestration"). Neither
module talks to a real Kafka broker or a real distributed event bus — `event-sourcing-snapshots`
uses H2 as its append-only event store, and `saga-choreography` uses Spring's in-process
`ApplicationEventPublisher` as an honest stand-in for a message broker. That keeps both modules
runnable on a laptop with zero setup while keeping the actual pattern being taught — event
replay + snapshotting in one module, decentralized event reaction in the other — completely
real and correct.

`saga-choreography` is best read next to
[`backend-design-patterns/saga-pattern`](../../The_Backend_Engineers_Field_Guide/backend-design-patterns/saga-pattern)
(Volume 1's orchestration saga) — same business scenario, same failure threshold, opposite
coordination style. Its README has a full side-by-side comparison.
