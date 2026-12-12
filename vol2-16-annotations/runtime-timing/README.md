# Runtime Timing Annotation

The reader scans `Workload` for `@Timed`, reads its label, invokes the selected method, and measures elapsed nanoseconds. The annotation has no behavior until this reflection reader acts on it.

Run `mvn spring-boot:run`, then `./curl.sh`.
