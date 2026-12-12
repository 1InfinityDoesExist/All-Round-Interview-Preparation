# N+1 Buggy

`GET /users-with-orders` calls `userRepository.findAll()` (1 query), then loops over the returned users and calls `user.getOrders()` on each one. `orders` is a lazy `@OneToMany`, so each of those calls triggers its own `SELECT ... FROM orders WHERE user_id = ?` the first time it's touched — 5 users means 1 + 5 = 6 total queries. Watch the console with SQL logging on to see it happen live.

Run:

```bash
mvn spring-boot:run
```
