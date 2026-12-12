# Annotations

| Project | Port | Demonstrates |
| --- | ---: | --- |
| `runtime-timing` | 9601 | Custom runtime annotation, reflection reader, and invocation |
| `retention-visibility` | 9602 | SOURCE, CLASS, and RUNTIME visibility |
| `repeatable-inherited` | 9603 | Repeatable annotations and precise inheritance rules |
| `annotation-proxy` | 9604 | Annotation interface, element values, defaults, and runtime proxy |
| `type-use` | 9605 | Runtime inspection of nested `TYPE_USE` annotations |
| `transactional-annotation` | 9606 | Annotation-driven proxy and self-invocation bypass |
| `compile-time-processor` | 9607 | JSR-269 processor and compiler-generated Java source |

Build all projects:

```bash
mvn clean verify
```

Run one project:

```bash
cd runtime-timing
mvn spring-boot:run
```

Every module contains a focused README and executable curl script.
