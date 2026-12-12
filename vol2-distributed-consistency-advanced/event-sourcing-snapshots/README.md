# Event Sourcing + Snapshots

Models a bank `Account` the way Chapter 3 (§4, "CQRS → Event Sourcing → Snapshots") describes:
**events are the source of truth, current state is derived.** There is no `current_balance`
column anywhere in this schema — only an append-only `account_event` table. Every balance you
ever see out of this service is *computed*, on request, by replaying rows from that table.

## The worked example

The book's exact five-event history for one account:

| # | Event | Amount | Running balance |
| --- | --- | ---: | ---: |
| 1 | `AccountOpened` | +100000 | 100000 |
| 2 | `LaptopPurchased` | -20000 | 80000 |
| 3 | `ATMWithdrawal` | -20000 | 60000 |
| 4 | `SalaryReceived` | +30000 | 90000 |
| 5 | `RentPaid` | -40000 | 50000 |

`amount` carries its own sign, so replay is always just "sum every amount in sequence order" —
never a type-switch on `eventType`. Post these five events via `POST /accounts/{id}/events` and
`GET /accounts/{id}/balance` returns `50000.00`.

## Two ways to compute the same balance

- **`GET /accounts/{id}/balance`** — the naive/traditional path. Loads and replays *every*
  event this account has ever recorded, from sequence 1. Correct, but gets slower forever as
  the history grows.
- **`GET /accounts/{id}/balance-fast`** — the optimized path. Loads the latest
  `account_snapshot` row (if one exists) and replays only the events with a sequence number
  *after* the snapshot's, adding the result to the snapshot's stored balance. Both endpoints
  must always agree — that agreement is the proof the snapshot shortcut is correct, not just
  fast.

A snapshot is saved automatically after every `app.snapshot-interval`-th event for an account
(default `3`, configurable in `application.properties`). Snapshots are a **read-side
performance shortcut layered on top of the event log — never a replacement for it.** No event
row is ever deleted because a snapshot exists; `GET /accounts/{id}/events` still returns the
full, untouched history regardless of how many snapshots have been taken.

### What was actually observed running this module

Posting the five events above against a fresh `acc-1`:

- A snapshot is created automatically right after event #3 (`3 % 3 == 0`):
  `AccountSnapshot{sequenceNumberAtSnapshot=3, balanceAtSnapshot=60000.00}`, visible via
  `GET /accounts/{id}/snapshots`.
- `GET /accounts/{id}/balance` → `{"balance":50000.00,"eventsReplayed":5}` — replayed all 5.
- `GET /accounts/{id}/balance-fast` → `{"balance":50000.00,"usedSnapshot":true,"eventsReplayedSinceSnapshot":2}`
  — replayed only events #4 and #5, adding them to the snapshot's `60000.00`.
- The application log confirms it explicitly:
  `[event-sourcing] replayed 2 events since snapshot for account acc-1` — 2, not 5, proving the
  snapshot genuinely skipped work rather than silently still replaying everything.

## Endpoints

| Method & Path | Purpose |
| --- | --- |
| `POST /accounts/{id}/events` | Append one event: `{"eventType":"...","amount":...}` |
| `GET /accounts/{id}/balance` | Full replay from sequence 1 (naive path) |
| `GET /accounts/{id}/balance-fast` | Snapshot + partial replay (optimized path) |
| `GET /accounts/{id}/events` | The complete, ordered, append-only event history |
| `GET /accounts/{id}/snapshots` | Debug: every snapshot saved for this account |

## Run

```bash
mvn spring-boot:run
```

Then, in another terminal:

```bash
./curl.sh
```
