# JIT Observer

The endpoint runs a bounded hot loop and reads the JVM's `CompilationMXBean` before and after it. Compilation time is JVM-wide, so it is evidence of JIT activity rather than proof that one specific method reached a particular tier. Repeat the curl to compare cold and warmed execution.

Run:

```bash
mvn spring-boot:run
```
