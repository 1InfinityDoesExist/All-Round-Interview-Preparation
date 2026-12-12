# Sealed Shapes

`Shape` permits only `Circle` and `Rectangle`. The service uses an exhaustive pattern-matching switch with no default branch. Adding another permitted subtype makes that switch a compile-time checklist.

Run:

```bash
mvn spring-boot:run
```

`curl.sh` covers both permitted shapes, an invalid dimension, and a type outside the sealed hierarchy.
