# Object Relationships Spring Boot Examples

These projects implement the code-oriented examples from `03_Object_Relationships.pdf`.

| Module | Port | Topic |
|---|---:|---|
| `relationship-map` | 8301 | IS-A, association, aggregation, composition, and dependency |
| `bidirectional-link` | 8302 | Keeping both ends of a bidirectional relationship consistent |
| `composed-stack` | 8303 | Composition and delegation instead of inheriting `ArrayList` |
| `instrumented-set` | 8304 | Fragile base class failure and forwarding-wrapper correction |
| `jpa-order-items` | 8305 | One-to-many ownership, cascade, and orphan removal |
| `jpa-enrollment` | 8306 | Many-to-many mapping through a join table |

Build:

```bash
mvn clean verify
```

Run one project:

```bash
mvn -pl relationship-map spring-boot:run
```
