# Constructor Dispatch

The unsafe scenario calls an overridable method from a parent constructor and observes the uninitialized child field. The safe scenario completes construction before invoking child behavior through a factory.

Run:

```bash
mvn spring-boot:run
```
