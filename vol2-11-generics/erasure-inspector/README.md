# Erasure Inspector

Reflection shows that `Box<String>` and `Box<Integer>` share one runtime class. The executable field type is `Object`, while the `Signature` metadata still exposes the generic declaration `T`.

Run:

```bash
mvn spring-boot:run
```

Use `./curl.sh`.
