# Bridge Methods

The endpoint calls `StringBox` polymorphically through `Box<String>` and uses reflection to identify the compiler-generated `set(Object)` bridge and its synthetic flag.

Run:

```bash
mvn spring-boot:run
```
