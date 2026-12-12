# Class Loading

Call `/class-loading/load` first. `Class.forName` uses `initialize=false`, producing the `Class` object without running static initialization. Call `/class-loading/initialize` to trigger initialization through active static use. Repeated calls show initialization happens once.

Run:

```bash
mvn spring-boot:run
```
