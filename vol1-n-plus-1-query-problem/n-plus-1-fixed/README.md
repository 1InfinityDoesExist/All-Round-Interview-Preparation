# N+1 Fixed

Same entities, same seed data, same `GET /users-with-orders` response shape as `n-plus-1-buggy`, but `UserRepository.findAllWithOrders()` uses `@Query("SELECT DISTINCT u FROM User u LEFT JOIN FETCH u.orders")` to pull every user and every one of their orders back in a single SQL query. Looping over the result to build the response DTOs touches no further queries, because `orders` already arrived with the users. `DISTINCT` is required because a join fetch on a one-to-many produces one row per order, which would otherwise duplicate a user with multiple orders in the returned list.

Run:

```bash
mvn spring-boot:run
```
