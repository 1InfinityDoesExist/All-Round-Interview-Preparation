# Enums, POJOs, and Immutable Classes

| Project | Port | Demonstrates |
| --- | ---: | --- |
| `enum-features` | 9201 | Enum fields, strategy bodies, switch, `EnumMap`, `EnumSet`, and parsing |
| `enum-singleton` | 9202 | Reflection and serialization behavior of enum singletons |
| `data-shapes` | 9203 | POJO, JavaBean, and record conventions |
| `record-validation` | 9204 | Compact record constructor validation |
| `immutable-team` | 9205 | Mutable-reference leak and defensive-copy fix |
| `record-deep-immutability` | 9206 | Shallow record components and deep-copy repair |

Build all:

```bash
mvn clean verify
```

Run one module:

```bash
cd enum-features
mvn spring-boot:run
```

Every module includes its own README and executable curl script.
