# Backend B

The second of two identical "backend-service" instances used by `lb-caller` to demonstrate client-side round-robin load balancing. Returns its own port number so the round-robin behavior is visible in the caller's output.

Run:

```bash
mvn spring-boot:run
```
