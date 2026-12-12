# Microservices Operations

Companion code for Book 2, Chapter 2 ("Microservices & Distributed Systems Patterns", topics 21-40): service discovery, centralized config, resilience, load balancing, service-to-service calls, the API gateway, and asynchronous/observability infrastructure. Each module is a standalone Spring Boot 3.5.16 app under its own `pom.xml`, `application.properties`, `README.md`, and `curl.sh`, following the same convention as the rest of the curriculum. Any module using Spring Cloud (Eureka, Config, Gateway, OpenFeign, LoadBalancer) imports the `spring-cloud-dependencies` BOM at version **2025.0.0** ("Northfields" train), the release train aligned with Spring Boot 3.5.x.

Modules are split into two categories:

- **Category A -- fully self-contained, runtime-verified**: no external infrastructure beyond the JVM. Each was actually started, curled, and observed behaving correctly, then killed.
- **Category B -- needs real external infrastructure** (a Kafka broker, Redis server, RabbitMQ broker, or Zipkin collector) that this sandbox doesn't have running. The code is real and complete (`mvn compile` passes) but was **not** runtime-executed end-to-end -- each module's own README says so explicitly and gives the `docker run` command to do it yourself.

For Actuator + Prometheus-format metrics (topic 38, Monitoring & Observability), see the sibling module `spring-boot-fundamentals/config-and-actuator` -- it's already covered there and isn't duplicated in this chapter.

## Category A -- Runtime-Verified

| Project | Port(s) | Demonstrates | Verified? |
|---|---|---|---|
| `service-discovery/eureka-server` + `eureka-client` | 9961, 9962 | Netflix Eureka registry (`@EnableEurekaServer`) + a real client auto-registering via `spring-cloud-starter-netflix-eureka-client` | **Yes.** Started both; after ~20s, `GET /eureka/apps` on the server showed `EUREKA-CLIENT` with `status: UP` on port 9962, and the client's own `/hello` responded. |
| `config-server/config-server` + `config-client` | 9963, 9964 | Spring Cloud Config Server on the **native** profile (classpath-backed, no git) serving `greeting.message` to a client that fetches it at startup | **Yes.** `GET /config-client/default` on the server and `GET /greeting` on the client returned the exact same string (`"Hello from the Config Server (native profile)!"`). |
| `circuit-breaker` | 9965 | Resilience4j `@CircuitBreaker` + fallback wrapping a flaky simulated downstream (fails every 3rd call, or on demand via `?fail=true`) | **Yes.** Forced 4 failures -> breaker tripped CLOSED->OPEN (`/circuit-state` confirmed `OPEN`); calls while OPEN short-circuited to the fallback via `CallNotPermittedException`; after the 5s wait, breaker moved to `HALF_OPEN` and processed real trial calls. |
| `client-side-load-balancing/lb-caller` + `backend-a` + `backend-b` | 9966, 9967, 9968 | `spring-cloud-starter-loadbalancer` with a hardcoded `ServiceInstanceListSupplier` (no Eureka) round-robining a `@LoadBalanced RestTemplate` across two instances | **Yes.** Six consecutive calls to `/call-backend` alternated `9967, 9968, 9967, 9968, 9967, 9968` exactly. |
| `service-to-service-feign/order-service` + `user-service` | 9969, 9970 | A real `@FeignClient` interface on `order-service` calling `user-service` over HTTP | **Yes.** `GET /orders/42` on order-service returned an order embedding the exact user JSON independently confirmed via `GET /api/users/42` on user-service; Feign debug logs showed the real `GET http://localhost:9970/api/users/42` request/response. |
| `api-gateway/gateway` + `backend-service` | 9971, 9972 | Spring Cloud Gateway with a `Path=/api/users/**` route forwarding to a backend | **Yes.** `GET /api/users/7` through the gateway (9971) and directly against the backend (9972) returned byte-identical responses, proving the route actually forwards. |

## Category B -- Compiled Only (Real External Infrastructure Required)

| Project | Port(s) | Demonstrates | Verified? |
|---|---|---|---|
| `kafka-messaging` | 9973 | Real `KafkaTemplate`/`@KafkaListener` producer-consumer pair for an `orders` topic, keyed by order ID, with manual ack + dead-letter recoverer | **Compiled only** (`mvn compile` passes). Needs a Kafka broker at `localhost:9092` (`docker run -p 9092:9092 apache/kafka`) to run end-to-end. |
| `redis-cache` | 9974 | Real Redis: `@Cacheable`/`@CacheEvict` cache-aside via `RedisCacheManager` (30-min TTL) + an atomic `INCR`-based rate limiter | **Compiled only** (`mvn compile` passes). Needs a Redis server at `localhost:6379` (`docker run -p 6379:6379 redis`) to run end-to-end. |
| `rabbitmq-messaging` | 9975 | Real `RabbitTemplate`/`@RabbitListener` pair via a Direct exchange -> durable queue -> routing key, manual ack, dead-letter-exchange argument | **Compiled only** (`mvn compile` passes). Needs a RabbitMQ broker at `localhost:5672` (`docker run -p 5672:5672 -p 15672:15672 rabbitmq:3-management`) to run end-to-end. |
| `distributed-tracing-zipkin/caller-service` + `downstream-service` | 9976, 9977 | Micrometer Tracing (Brave bridge) + Zipkin reporter on both services; trace context auto-propagates across an instrumented `RestTemplate` call, plus a custom business-context span | **Compiled only** (`mvn compile` passes, both modules). Needs a Zipkin collector at `localhost:9411` (`docker run -d -p 9411:9411 openzipkin/zipkin`) to see an assembled trace. |

## Notes on the build

- `mvn -o compile` at this directory's root builds the full 17-app reactor offline once all Spring Cloud / Kafka / Redis / AMQP / Micrometer Tracing artifacts are cached locally (they are, after the work that produced this module).
- The Spring Cloud BOM (`spring-cloud-dependencies:2025.0.0`) was **not** pre-cached in this sandbox's local `.m2` repository (only up to `2024.0.0` was) and had to be fetched from Maven Central once per new artifact; every module that needed it now has it cached for offline rebuilds.
- One real bug found and fixed during runtime verification: `circuit-breaker`'s `@CircuitBreaker`/fallback silently did nothing (exceptions propagated straight past it as raw 500s) until `spring-boot-starter-aop` was added explicitly -- `resilience4j-spring-boot3`'s `CircuitBreakerAspect` needs AspectJ weaving support that isn't pulled in by default.
