# Collection Initialization

This project compares double-brace initialization, an ordinary mutable `HashMap`, and `Map.of`. Reflection exposes the anonymous subclass and its captured outer object. Mutation succeeds for the ordinary map, while the immutable factory rejects it.

Run:

```bash
mvn spring-boot:run
```

Use `curl.sh` for comparison, successful mutation, immutable failure observation, and an unknown style error.
