# Runtime Safety

The API catches and reports three late failures that compile-time generic safety normally prevents: a raw-list cast, a covariant array store, and polluted generic varargs. No error escapes the request.

Run:

```bash
mvn spring-boot:run
```

Use `./curl.sh`.
