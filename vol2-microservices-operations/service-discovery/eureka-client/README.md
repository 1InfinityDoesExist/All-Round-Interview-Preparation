# Eureka Client

A minimal Spring Boot service that registers itself with the `eureka-server` module (`spring-cloud-starter-netflix-eureka-client` on the classpath auto-configures registration; `@EnableEurekaClient` is not required). Exposes `/hello` so it does something beyond just registering.

Run (after starting `eureka-server` on port 9961):

```bash
mvn spring-boot:run
```
