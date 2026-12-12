# Beans & IoC

Three beans, three lifecycles: `SingletonCounterService` is created once and shared by every
caller (the default scope), `PrototypeCounterService` is created fresh every time it's pulled
from an `ObjectProvider`, and `RequestCounterService` is created once per HTTP request behind a
CGLIB scoped proxy (`proxyMode = ScopedProxyMode.TARGET_CLASS`) so it can be injected into the
singleton-scoped `ScopeController` at startup without Spring complaining that the `request` scope
isn't active yet.

Each bean stamps its own `Integer.toHexString(System.identityHashCode(this))` as an
`instanceId` at construction time. Hitting `GET /scopes` twice in a row proves the point: the
singleton's ID is identical both times, the prototype's ID is different every time, and the
request-scoped ID is different every time too (because each call is a new HTTP request).

Run:

```bash
mvn spring-boot:run
```
