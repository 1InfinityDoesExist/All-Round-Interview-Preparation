# Instrumented Set

The inherited implementation reproduces the fragile base class error: `HashSet.addAll` calls the overridden `add`, causing a count of six. The forwarding wrapper counts exactly three.

Run:

```bash
mvn spring-boot:run
```
