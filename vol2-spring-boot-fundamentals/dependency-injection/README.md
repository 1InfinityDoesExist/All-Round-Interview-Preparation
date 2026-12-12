# Dependency Injection

The same tiny service -- "fetch a greeting template from a repository dependency, then format
it with a name" -- implemented three times, once per injection style:

- `ConstructorInjectedGreetingService` (recommended default): `private final` field, dependency
  visible in the constructor signature, trivially unit-testable with plain `new`, fails fast at
  startup on a missing/circular dependency.
- `SetterInjectedGreetingService`: appropriate for genuinely optional dependencies with a
  sensible default; the field can't be `final`.
- `FieldInjectedGreetingService`: **not recommended** for production code -- shown only for
  contrast. Concise, but hides the dependency from the class's public API and is harder to
  test without a Spring context.

`GET /greetings?name=...` calls all three and returns identical greetings from each, proving
injection style is purely an implementation-detail choice that never changes runtime behavior.

Run:

```bash
mvn spring-boot:run
```
