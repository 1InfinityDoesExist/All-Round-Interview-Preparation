# Distributed Cache Pattern

The sibling `cache-aside-pattern` module (in `backend-design-patterns`) demonstrates the
check-cache/fall-through/populate *mechanics* with one single shared `ConcurrentHashMap`
standing in for Redis. This module demonstrates something that module deliberately
doesn't: the *distributed/sharded* angle — a real Redis Cluster or Memcached deployment
isn't one big map, it's several independent nodes, each owning a slice of the keyspace,
with a deterministic hashing rule deciding which node owns which key.

`DistributedCacheCluster` simulates 3 partitions (`node-A`, `node-B`, `node-C`), each its
own `CacheNode` (its own `ConcurrentHashMap`). `partitionFor(key)` computes
`Math.floorMod(key.hashCode(), 3)` — the simplified version of the hash-ring routing a
real cluster client uses — so the *same key always resolves to the same partition*, on
every call. `GET /products/{id}` routes to that one partition, checks it (a `HIT` returns
straight from that node; a `MISS` falls through to the H2-backed database, then populates
*that specific partition*, never a different one), and the response's
`servedByPartition` field shows exactly which simulated node answered. `GET
/cache/partitions` is an observability endpoint showing how many keys each node currently
owns, so you can see the keyspace actually spread across nodes rather than piling onto one.

Run:

```bash
mvn spring-boot:run
```
