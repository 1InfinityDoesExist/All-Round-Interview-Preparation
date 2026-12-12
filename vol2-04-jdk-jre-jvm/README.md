# JDK, JRE, JVM, and JIT Spring Boot Examples

These projects implement the code-oriented examples from `04_JDK_JRE_JVM.pdf`.

| Module | Port | Topic |
|---|---:|---|
| `runtime-inspector` | 8401 | JDK/JVM properties, runtime areas, memory pools, and class loaders |
| `class-loading` | 8402 | Loading without initialization versus first active use |
| `class-file-inspector` | 8403 | `CAFEBABE`, class-file versions, and invalid magic rejection |
| `jit-observer` | 8404 | Compilation MXBean metrics and repeatable hot-loop execution |

Build:

```bash
mvn clean verify
```

Run one module:

```bash
mvn -pl runtime-inspector spring-boot:run
```
