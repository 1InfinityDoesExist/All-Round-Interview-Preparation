# Eureka Server

A real Netflix Eureka service registry (`@EnableEurekaServer`). Does not register with itself (`register-with-eureka=false`, `fetch-registry=false`). Companion module `eureka-client` registers with this server on startup.

Run:

```bash
mvn spring-boot:run
```

Dashboard: http://localhost:9961/
Raw registry (XML): http://localhost:9961/eureka/apps
