# Order Service (OpenFeign caller)

`UserClient` is a `@FeignClient` interface consumed by `OrderController`. `GET /orders/{userId}` calls `user-service` (port 9970) over real HTTP via Feign and embeds the fetched user in the order response, proving the service-to-service call actually happened (not a stub).

Run (after starting `user-service` on port 9970):

```bash
mvn spring-boot:run
```
