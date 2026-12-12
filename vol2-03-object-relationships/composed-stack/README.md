# Composed Stack

The inherited stack leaks the entire `ArrayList` API, allowing invalid positional operations. The composed stack delegates only `push`, `pop`, and `size` to a replaceable `Deque`.

Run:

```bash
mvn spring-boot:run
```
