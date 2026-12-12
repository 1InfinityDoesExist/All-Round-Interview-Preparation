# Session Authentication

Traditional, stateful, server-side session authentication with Spring Security. The server does the remembering: after login it holds an `HttpSession` record in memory and hands the client a `JSESSIONID` cookie that means nothing on its own except as a lookup key into that record. Compare this module directly against its sibling, [`../jwt-authentication`](../jwt-authentication/README.md), which solves the same problem the stateless way.

## How it works

- `SecurityConfig` registers a `SecurityFilterChain` with `SessionCreationPolicy.IF_REQUIRED` -- Spring Security's actual default, spelled out explicitly here for clarity. A session is created the moment something needs to store state in it, which happens as soon as login succeeds.
- A `UserDetailsService` bean (`InMemoryUserDetailsManager`) holds three hardcoded, BCrypt-hashed demo accounts: `alice`/`alice123`, `bob`/`bob123`, `carol`/`carol123` -- the same three accounts as the JWT module, so both are directly comparable with the same login call.
- `POST /auth/login` takes `{"username":"...","password":"..."}`, authenticates it through the standard Spring Security `AuthenticationManager` (backed by that `UserDetailsService`), and then **explicitly** saves the resulting `SecurityContext` into the `HttpSession` via `HttpSessionSecurityContextRepository`.
- `GET /api/profile` is protected by `anyRequest().authenticated()`. On each request, Spring Security's `SecurityContextHolderFilter` reloads the `Authentication` from the session (via the same repository) before the request reaches the controller, which reads the username off `SecurityContextHolder.getContext().getAuthentication()`.
- `POST /auth/logout` calls `HttpSession#invalidate()` directly and clears the `SecurityContextHolder`. This is real, server-side revocation: the session record backing that `JSESSIONID` cookie stops existing.

## A Spring Security 6.x pitfall worth knowing about

The explicit `securityContextRepository.saveContext(...)` call in `AuthController#login` is not optional boilerplate -- it's required. Spring Security 6's `SecurityContextHolderFilter` (which replaced the older `SecurityContextPersistenceFilter`) only **loads** the context from the session at the start of a request; unlike its predecessor, it does **not** automatically save it back at the end. Skip that line and login still looks like it "succeeds" -- you get a `200` back, and the servlet container still opens a session and sets a cookie -- but the very next request comes back anonymous, because nothing was ever actually written into that session. This module writes it explicitly so it's real.

## CSRF: turned off here, but don't do that in a real browser app

`SecurityConfig` disables CSRF protection so this module's login/logout endpoints are reachable with plain, no-frills `curl` calls, matching the rest of this demo's style. **A real session-cookie web app should not do this.** Spring Security enables CSRF protection by default for exactly the reason the book's chapter calls out: because the browser attaches the session cookie automatically to every request to a domain -- including ones triggered by a malicious third-party page the user merely has open in another tab -- session-cookie auth is inherently susceptible to forged cross-site requests unless the server also demands a CSRF token the attacker's page can't obtain. Bearer-token APIs like `jwt-authentication` don't have this problem, because nothing is attached to a request automatically; the client has to deliberately set the `Authorization` header itself.

## The concrete advantage: logout is real, and instant

This is the exact thing the `jwt-authentication` module's README is honest about *not* being able to do cheaply: revoke access immediately. Here, `POST /auth/logout` deletes the session record server-side. Any subsequent request bearing the same `JSESSIONID` cookie is treated as anonymous -- not because the cookie's value is checked and found "expired," but because there is nothing left on the server for it to look up. No blocklist, no key rotation, no extra infrastructure. This immediacy is session auth's headline advantage over stateless JWTs, at the cost of the server needing to hold state at all (which is what makes horizontal scaling harder without a shared store like Redis -- see the book chapter's `@EnableRedisHttpSession` example, not implemented here to keep this module dependency-free).

## Runtime-verified behavior

Started with `mvn -o spring-boot:run` on port 9997 and driven with real `curl` calls using a cookie jar (see `curl.sh`):

| Step | Call | Result |
|---|---|---|
| a | `GET /api/profile` with no session cookie | `403` |
| b | `POST /auth/login` with `bob`/`bob123`, `-c cookies.txt` to save the response cookie | `200` with `{"username":"bob","status":"logged in"}`, and a `JSESSIONID` cookie written to the jar |
| c | `GET /api/profile` with `-b cookies.txt` | `200` with `{"username":"bob"}` |
| d | `POST /auth/logout` with `-b cookies.txt` | `200` |
| e | `GET /api/profile` again with the **same** now-invalidated cookie | `403` -- proving logout genuinely killed server-side access immediately, the exact thing JWT can't do without extra infrastructure |

## Run it yourself

```bash
mvn spring-boot:run
```

Then, in another terminal:

```bash
./curl.sh
```
