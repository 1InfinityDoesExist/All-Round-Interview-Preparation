# Liskov Shapes

The first scenario executes the classic `Square extends Rectangle` violation and produces area 16 where client code expects 20. The corrected model uses independent immutable `Shape` implementations.

Run:

```bash
mvn spring-boot:run
```
