# OOP Fundamentals Spring Boot Examples

These independent applications implement the code-oriented examples from `01_OOPs_Fundamentals.pdf`.

| Module | Port | Demonstrates |
|---|---:|---|
| `bank-account` | 8101 | Encapsulated state and guarded behavior |
| `order-collaboration` | 8102 | Objects collaborating to place and pay for an order |
| `pass-by-value` | 8103 | Visible mutation versus invisible reference reassignment |
| `equality-contract` | 8104 | Correct and broken `equals`/`hashCode` behavior |
| `immutable-money` | 8105 | Immutable value objects that return new values |

Build every module:

```bash
mvn clean verify
```

Run one module:

```bash
mvn -pl bank-account spring-boot:run
```

Each module has its own `README.md` and `curl.sh`.
