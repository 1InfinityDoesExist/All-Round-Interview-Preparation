# Consistent Hashing

A from-scratch consistent hash ring, exposed over HTTP. No client library — `ConsistentHashRing<T>`
is a plain Java class backed by a `TreeMap<Long, T>` keyed by hash value, guarded by `synchronized`
methods so it's safe to share across concurrent request threads.

## Why not just `hash(key) % N`?

With naive modulo hashing, the moment the number of nodes `N` changes (one joins or crashes),
the modulus changes and almost **every** key gets reassigned to a different node — even keys
that had nothing to do with the node that joined or left. For a cache or a sharded store, that
means a near-total wave of misses hitting the database all at once. Consistent hashing fixes
this by hashing both nodes and keys into the same numeric space (a ring) and giving each key to
the first node found walking clockwise from the key's position — so adding or removing one node
only affects the keys sitting in the ring segment right next to it, roughly `1/N` of the total
keyspace, not all of it.

## How the ring works

- Both node ids and lookup keys are hashed with **MD5**, truncated to the first 8 bytes of the
  digest folded into a `long` — a real, well-distributed hash function, not `String.hashCode()`
  alone.
- `getNode(key)` hashes the key and finds the next node at or after that hash via
  `TreeMap.ceilingEntry`; if nothing is found (the key's hash is past every node's hash), it
  wraps around to `TreeMap.firstEntry` — that's the "ring" part.
- **Virtual nodes**: `addNode(node)` doesn't place the physical node on the ring once — it places
  **150** replicas (`node-A#0` … `node-A#149`), scattered across the ring by hashing each replica
  id separately. With only a handful of physical nodes hashed to a single point each, pure chance
  can give one node a disproportionately large arc of the ring (and a disproportionate share of
  traffic). Spreading many small virtual replicas per physical node smooths that out — the law of
  large numbers takes over and every physical node ends up with a roughly even share of the
  keyspace — and it also means that when a node joins or leaves, the resulting key movement is
  spread thinly across many neighboring physical nodes instead of dumped entirely onto one.

## Endpoints

- `POST /ring/nodes/{nodeId}` — adds a node (201, or 409 if it already exists).
- `DELETE /ring/nodes/{nodeId}` — removes a node (200, or 404 if unknown).
- `GET /ring/lookup/{key}` — returns the node currently responsible for `key`.

## The demo

`curl.sh` adds 3 nodes, looks up 12 keys, adds a 4th node, and looks up the *same* 12 keys again.
Because the hash function is deterministic, this is fully reproducible: with 3 nodes
(`node-A`/`node-B`/`node-C`) and 150 virtual replicas each, exactly **2 of the 12 keys**
(`order-7`, `order-10`) move to the new `node-D` — every other key maps to the exact same node
it did before `node-D` joined. That's the whole point: a small, localized fraction remaps, not
"almost everything," the way plain `hash(key) % N` would behave.

Run `mvn spring-boot:run`, then `./curl.sh`.
