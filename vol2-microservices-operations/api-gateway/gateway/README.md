# API Gateway

A real Spring Cloud Gateway (WebFlux/Netty, non-blocking) with a `Path=/api/users/**` route predicate forwarding to `gateway-backend-service` on port 9972. No Eureka -- the route's `uri` is an explicit `http://localhost:9972` instead of `lb://`.

Run (after starting `backend-service` on port 9972):

```bash
mvn spring-boot:run
```
