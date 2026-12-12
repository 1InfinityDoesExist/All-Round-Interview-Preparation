# Config & Actuator

`spring-boot-starter-actuator` auto-configures a whole family of operational endpoints, but by
default only `/actuator/health` and `/actuator/info` are reachable over HTTP -- everything else
exists internally and is not web-accessible until you opt in. This module opts in to exactly
three:

```properties
management.endpoints.web.exposure.include=health,info,metrics
```

**Why not `management.endpoints.web.exposure.include=*`?** Because several actuator endpoints
are genuinely sensitive: `/actuator/heapdump` returns a full JVM heap snapshot that can contain
live database credentials, API keys, and session tokens; `/actuator/env` and
`/actuator/configprops` can leak resolved configuration, including secrets that were only meant
to live in environment variables; `/actuator/beans` exposes your entire internal wiring graph.
Exposing all of that unauthenticated is not a theoretical risk -- unauthenticated
`/actuator/heapdump` endpoints left open to the internet have led to real, documented
credential-leak incidents. The safe default is an explicit allow-list (as above), never `*`,
and anything beyond `health`/`info`/`metrics` should additionally sit behind authentication
and/or a separate internal-only management port in a real deployment.

`DemoInfoContributor` is a custom `InfoContributor` bean -- any bean implementing that interface
is picked up automatically and merged into `/actuator/info` alongside the static `info.*`
properties already in `application.properties`.

The same configuration expressed as `application.yml` (functionally identical):

```yaml
management:
  endpoints:
    web:
      exposure:
        include: health,info,metrics
  endpoint:
    health:
      show-details: when-authorized

info:
  app:
    name: config-and-actuator
    description: Demonstrates Spring Boot Actuator with a deliberately narrow exposure list.
```

Run:

```bash
mvn spring-boot:run
```
