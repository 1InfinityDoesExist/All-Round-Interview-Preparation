# System Design Fundamentals

Runnable companion code for *The Backend Engineer's Field Guide* (Chapter 1 — Client, Server &
Networking Basics). Each module implements one core system-design mechanism **from scratch** — no
Redis, no third-party rate-limiting or sharding library — as a plain, correct Java class, wrapped
in a small Spring Boot app so its behavior is visible over real HTTP requests.

| Project | Port | Demonstrates |
| --- | ---: | --- |
| `rate-limiter` | 9951 | A thread-safe Token Bucket (`synchronized`, time-based refill) per caller id — requests succeed until the bucket empties, then get `429 Too Many Requests` |
| `consistent-hashing` | 9952 | A `TreeMap`-backed hash ring with 150 virtual nodes per physical node — adding a 4th node remaps only a small fraction of keys, not all of them |

Build everything with `mvn clean verify`. Each module has its own README and executable `curl.sh` —
start one with `mvn spring-boot:run` (run from inside that module's directory) and then run its
`curl.sh` in another terminal to see the mechanism in action.

## `rate-limiter`

Implements the **Token Bucket** algorithm: a bucket holds up to 5 tokens, refilling at 1
token/second based on real elapsed time. `RateLimiterService` keeps one independent bucket per
caller id, so different clients never share or steal each other's quota. `GET
/api/resource/{clientId}` consumes a token and returns 200 if one was available, or 429 if the
bucket was empty. Verified at runtime: firing 7 requests back to back for one client let the
first 5 through and rejected the 6th and 7th with 429; a different client's bucket was completely
unaffected; after a few seconds' wait the first client's bucket had refilled and let another
request through.

## `consistent-hashing`

Implements a **consistent hash ring**: node ids and keys are hashed with MD5 into the same
numeric space, and a key belongs to the next node clockwise on the ring (`TreeMap.ceilingEntry`,
wrapping to `firstEntry`). Each physical node is placed on the ring as 150 virtual-node replicas
to keep load evenly distributed. `POST /ring/nodes/{nodeId}`, `DELETE /ring/nodes/{nodeId}`, and
`GET /ring/lookup/{key}` expose the ring over HTTP. Verified at runtime: with 3 nodes and 12 test
keys, adding a 4th node remapped only 2 of the 12 keys to the new node — the other 10 stayed
exactly where they were, in contrast to naive `hash(key) % N`, where changing the node count would
reshuffle nearly every key at once.
