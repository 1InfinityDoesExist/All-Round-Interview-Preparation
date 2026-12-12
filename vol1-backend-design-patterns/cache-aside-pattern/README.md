# Cache-Aside Pattern

`ProductService.getProduct` checks `SimpleCache` (a `ConcurrentHashMap`-backed stand-in for Redis) first.
On a hit it returns straight from memory. On a miss it falls through to the database — deliberately
slowed down with `Thread.sleep(150)` so the difference is obvious — then backfills the cache before
returning. `updatePrice` writes to the database and *evicts* (never updates) the cache entry, forcing the
next read to repopulate it from fresh data. The response's `source` field tells you which path just ran.

Run:

```bash
mvn spring-boot:run
```
