# Inner-Class Retention

The registry represents a long-lived event bus. Registering `Screen.ClickHandler` retains its enclosing `Screen` through a compiler-generated outer field. Registering `Screen.SafeClickHandler`, a static nested class, stores only the screen identifier. Explicit unregistering breaks either retention path.

Payloads are limited to 256 KiB for a safe demonstration.

Run:

```bash
mvn spring-boot:run
```

Use `curl.sh` for unsafe, safe, cleanup, and invalid-size cases.
