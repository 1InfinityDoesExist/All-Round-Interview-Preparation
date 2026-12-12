# N+1 Query Problem

| Project | Port | Demonstrates |
| --- | ---: | --- |
| `n-plus-1-buggy` | 9921 | `findAll()` plus a lazy `user.getOrders()` call inside a loop — 1 query for the users, then one more query per user |
| `n-plus-1-fixed` | 9922 | The same data and the same response shape, but loaded with one `LEFT JOIN FETCH` query instead |

Build everything with `mvn clean verify`. Each module has its own README and executable `curl.sh`.

Both apps seed the same 5 users (2 or 3 orders each) on startup and expose the same endpoint,
`GET /users-with-orders`, returning the same JSON shape. The only difference is how the
repository loads the `orders` association — which is exactly the point.

To see the bug and the fix for yourself:

1. Start `n-plus-1-buggy` (`cd n-plus-1-buggy && mvn spring-boot:run`) and hit
   `GET http://localhost:9921/users-with-orders` (or run its `curl.sh`). Count the
   `select ...` lines printed in the console after the request: with 5 seeded users you should
   see 6 — 1 `select ... from users` followed by 5 separate
   `select ... from orders where user_id=?`, one per user.
2. Stop it, start `n-plus-1-fixed` (`cd n-plus-1-fixed && mvn spring-boot:run`) and hit
   `GET http://localhost:9922/users-with-orders` (or run its `curl.sh`). Count the `select ...`
   lines again: there should be exactly 1 — a single query with a `left outer join` that pulls
   every user and every order back together.

Same data, same output, one query instead of six. That gap only gets wider as the number of
users grows: 50 users is 51 queries for the buggy version and still just 1 for the fixed one.
Both modules log every SQL statement (`spring.jpa.show-sql=true`,
`logging.level.org.hibernate.SQL=DEBUG`) and enable Hibernate's statistics collector
(`hibernate.generate_statistics=true`) so the query count is directly visible, not something
you have to take on faith.
