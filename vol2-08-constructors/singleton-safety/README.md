# Singleton Safety

The endpoint uses reflection to create a second instance despite a private constructor, then attempts the same operation against an enum constructor and observes JVM rejection.

Run:

```bash
mvn spring-boot:run
```
