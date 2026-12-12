# Variables and Data Types Spring Boot Examples

| Module | Port | Topic |
|---|---:|---|
| `numeric-overflow` | 8501 | Silent overflow, exact arithmetic, and midpoint formulas |
| `decimal-money` | 8502 | Binary floating-point versus decimal money |
| `wrapper-cache` | 8503 | Autoboxing caches and identity traps |
| `floating-special-values` | 8504 | NaN and signed-zero comparison |
| `variable-semantics` | 8505 | Primitive/reference copies, shadowing, and compound assignment |

Build:

```bash
mvn clean verify
```

Run one module:

```bash
mvn -pl numeric-overflow spring-boot:run
```
