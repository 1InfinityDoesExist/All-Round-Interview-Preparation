# Super-Type Token

`Class<T>` represents a reifiable simple type such as `String`, but not `List<String>`. An anonymous subclass of `TypeReference<List<String>>` retains that parameterized superclass signature for reflection.

Run:

```bash
mvn spring-boot:run
```

Use `./curl.sh`.
