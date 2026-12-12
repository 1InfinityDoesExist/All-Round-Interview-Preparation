# Capture Semantics

A lambda copies an effectively-final primitive value into its runtime object. When it captures an object reference, the reference value stays fixed while the referenced object's state can still change. The response also returns legal and rejected source forms as data.

Run:

```bash
mvn spring-boot:run
```

`curl.sh` includes a successful capture and invalid input.
