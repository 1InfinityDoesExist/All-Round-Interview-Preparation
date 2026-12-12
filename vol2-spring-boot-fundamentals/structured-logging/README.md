# Structured Logging

`UserLookupService` uses SLF4J directly (`LoggerFactory.getLogger(...)`, the same field Lombok's
`@Slf4j` would generate for you) at four levels across a small request-handling flow:

- `log.info("Fetching user with id: {}", id)` -- a request happened; always useful, cheap enough
  to leave on in production.
- `log.debug("User found: {}", name)` -- development/troubleshooting detail; noisy at scale.
- `log.warn("No user found for id: {}", id)` -- an expected, recoverable failure case.
- `log.error("Failed to create user with id={}", id, ex)` -- an exception, logged in full
  (message + stack trace) server-side before the global exception handler decides what the
  *client* actually sees.

Every call uses SLF4J's `{}` parameterized placeholders, never string concatenation --
`log.info("Fetching user " + id)` would build that string on *every* call regardless of whether
`INFO` is even enabled, while `log.info("Fetching user with id: {}", id)` only pays that cost
when the level is actually active. This matters most for the `DEBUG` calls: in a production
system running at `INFO`, a concatenation-based debug line still costs a string build on every
invocation, while the parameterized version costs nothing.

`GET /users/{id}` and `POST /users` exercise all four levels -- run `curl.sh` and watch the
`mvn spring-boot:run` console output line up with each call.

**What to actually enable where:**

- **Local dev**: `logging.level.com.codivora.education.structuredlogging=DEBUG` (as shipped in
  this module's `application.properties`) -- you want the detail while you're actively working
  on the code.
- **Production**: `INFO` for your own application code, `WARN` for `root` and noisy third-party
  packages (Hibernate SQL logging, connection pool internals, etc.) unless you're actively
  chasing an incident, in which case `/actuator/loggers` lets you bump a specific package to
  `DEBUG` live, without a restart. Never log full request/response bodies, passwords, tokens, or
  other PII at any level, even `DEBUG` -- log aggregation systems are often less access-restricted
  than the production database itself.

Run:

```bash
mvn spring-boot:run
```
