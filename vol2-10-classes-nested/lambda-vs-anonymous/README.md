# Lambda Versus Anonymous Class

Runtime reflection makes the mechanisms visible: the anonymous implementation is a named class file with its own `this`; the lambda implementation is a hidden synthetic class linked from an `invokedynamic` call site, and lambda `this` resolves to the enclosing object.

Run:

```bash
mvn spring-boot:run
```

Use `./curl.sh`.
