# Four Pillars of OOP Spring Boot Examples

These applications implement the code-oriented examples from `02_Four_Pillars_of_OOPs.pdf`.

| Module | Port | Topic |
|---|---:|---|
| `payment-pillars` | 8201 | Encapsulation, abstraction, inheritance, and polymorphism together |
| `member-dispatch` | 8202 | Overridden methods versus hidden fields and static methods |
| `override-contract` | 8203 | Covariant returns, wider access, and narrower checked exceptions |
| `constructor-dispatch` | 8204 | Unsafe overridable constructor calls and safe factory initialization |
| `defensive-copy` | 8205 | Encapsulation leaks and defensive copying |
| `modern-interface` | 8206 | Default, static, private, and sealed interface features |
| `liskov-shapes` | 8207 | A substitution violation and corrected shape model |

Build everything:

```bash
mvn clean verify
```

Run one project:

```bash
mvn -pl payment-pillars spring-boot:run
```
