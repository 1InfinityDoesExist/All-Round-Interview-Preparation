# Advanced Architecture Patterns

Runnable companion code for *The Backend Engineer's Field Guide, Volume 2* (Chapter 2, Part 2
— Advanced Production Architecture Patterns). Each module is a small, self-contained Spring
Boot app (H2 in-memory database where a module needs persistence, no external infrastructure
required) that makes one pattern's mechanics visible end-to-end.

| Project | Port | Demonstrates |
| --- | ---: | --- |
| `failover-pattern` | 9981 | A `FailoverRouter` that tries a primary service first and falls through to a secondary on failure, logging the failover event |
| `aggregator-pattern` | 9982 | Fanning out 3 simulated downstream calls with `CompletableFuture.supplyAsync` + `allOf(...)` in parallel, proven by measured total latency vs. summed latency |
| `blue-green-deployment` | 9983 | A `TrafficRouter` flag that cuts traffic between two live "Blue"/"Green" environments instantly, with zero-restart rollback |
| `soft-delete-pattern` | 9984 | Logical deletion (`is_deleted` + `deleted_at`) instead of a real `DELETE`, with a default filtered list, an admin "deleted" view, and restore |
| `distributed-cache-pattern` | 9985 | Hash-based key routing across 3 simulated cache-node partitions, showing which partition served a hit/miss and that a key always routes to the same node |
| `anti-corruption-layer-pattern` | 9986 | A `PaymentAdapter` translating an intentionally ugly legacy payment format into a clean, well-typed domain record, so nothing outside the ACL ever sees the legacy shape |

Build everything with `mvn clean verify`. Each module has its own README and executable `curl.sh` —
start one with `mvn spring-boot:run` (run from inside that module's directory) and then run its `curl.sh`
in another terminal to see the pattern in action.

None of these modules talk to a real load balancer, Kubernetes Service, Redis Cluster, or external
payment gateway — that would require infrastructure this repo doesn't assume you have running.
Instead, each one substitutes an honest, clearly-labeled in-process stand-in (a mutable "which
environment is active" field instead of a Kubernetes Service selector, a hashed set of
`ConcurrentHashMap` partitions instead of a real Redis Cluster ring, an in-memory legacy-shaped
`Map` instead of a real SOAP/mainframe client) so the *pattern* — the part that's actually being
taught — is real and correct, while the infrastructure around it stays runnable on a laptop with
zero setup.
