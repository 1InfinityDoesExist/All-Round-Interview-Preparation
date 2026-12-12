# Classes and Nested Classes

The PDF's executable ideas are separated into six Spring Boot applications.

| Project | Port | Demonstrates |
| --- | ---: | --- |
| `sealed-shapes` | 9001 | Sealed hierarchy and exhaustive pattern switch |
| `nested-kinds` | 9002 | Static nested, inner, local, anonymous, interface, and enum types |
| `inner-class-retention` | 9003 | Hidden outer reference and static-nested fix |
| `capture-semantics` | 9004 | Effectively-final value capture and mutable referenced objects |
| `lambda-vs-anonymous` | 9005 | Runtime differences between lambdas and anonymous classes |
| `collection-initialization` | 9006 | Double-brace initialization versus ordinary and immutable maps |

Build everything:

```bash
mvn clean verify
```

Run one module:

```bash
cd sealed-shapes
mvn spring-boot:run
```

Each module has a focused README and `curl.sh` with successful and failing scenarios.
