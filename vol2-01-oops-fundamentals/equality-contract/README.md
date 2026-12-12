# Equality Contract

The endpoint compares three executable scenarios:

- Correct value equality using the same fields for `equals` and `hashCode`
- An equal key without a matching `hashCode`
- A key whose equality fields change after insertion

Run:

```bash
mvn spring-boot:run
```
