# User Service

Plain REST service (no Feign, no discovery) that `order-service` calls via a `@FeignClient`. Exposes `GET /api/users/{id}`.

Run:

```bash
mvn spring-boot:run
```
