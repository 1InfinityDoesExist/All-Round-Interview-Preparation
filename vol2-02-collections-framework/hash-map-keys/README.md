# HashMap Keys

Use `mode=immutable` for a stable key lookup and `mode=mutable` for the vanishing-key failure. The response also proves that equal keys replace values, colliding unequal keys coexist, HashMap accepts one null key, and ConcurrentHashMap rejects nulls.

Run `mvn spring-boot:run`, then `./curl.sh`.
