# Generic Box and Pair

`Box<T>` keeps one element type consistent across `set` and `get`. `Pair<A,B>.of` declares independent method type parameters and lets the compiler infer both from its arguments.

Run:

```bash
mvn spring-boot:run
```

The curl script creates string and integer boxes and a heterogeneous pair.
