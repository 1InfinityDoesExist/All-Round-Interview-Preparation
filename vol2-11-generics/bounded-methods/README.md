# Bounded Generic Methods

The service uses `<T> T firstOrNull` to preserve the element type and `<T extends Comparable<T>> T max` to unlock type-safe comparison. Empty input demonstrates the nullable generic result; null elements are rejected.

Run:

```bash
mvn spring-boot:run
```

Use `./curl.sh`.
