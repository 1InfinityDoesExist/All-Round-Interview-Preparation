# JWT Authentication

Stateless authentication with a hand-rolled Spring Security filter chain. There is no server-side session anywhere in this module -- every request carries its own proof of identity in an `Authorization: Bearer <token>` header, and the server verifies that proof purely by recomputing a signature. Compare this module directly against its sibling, [`../session-authentication`](../session-authentication/README.md), which solves the same problem the traditional, stateful way.

## How it works

- `SecurityConfig` registers a `SecurityFilterChain` with `SessionCreationPolicy.STATELESS` -- Spring Security is explicitly told never to create or read an `HttpSession`. CSRF protection is disabled, which is correct (not just convenient) for a pure bearer-token API: CSRF exploits the browser's automatic, ambient attachment of cookies to requests, and there is no cookie here for a forged cross-site request to ride along on.
- `JwtAuthenticationFilter` (extends `OncePerRequestFilter`) runs on every request, reads the `Authorization` header, and if it's a `Bearer <token>`, asks `JwtService` to validate it. A valid token gets its claims turned into a `UsernamePasswordAuthenticationToken` that's placed on the `SecurityContextHolder` for the duration of that request only -- nothing is cached or persisted anywhere.
- `JwtService` signs and verifies tokens with **HS256** using the `io.jsonwebtoken` (JJWT) 0.12.6 API. Claims are the minimum useful set: `sub` (username), `iat`, and `exp` (issued-at + 15 minutes).
- `POST /auth/login` checks credentials against `DemoUserStore`, a hardcoded, BCrypt-hashed, in-memory user table (`alice`/`alice123`, `bob`/`bob123`, `carol`/`carol123` -- same three accounts as the session module, so both are directly comparable). On success it returns a signed JWT string.
- `GET /api/profile` is protected by the filter chain's `anyRequest().authenticated()` rule. It reads the authenticated username straight off `SecurityContextHolder.getContext().getAuthentication()`.

## The signing key -- and why it's hardcoded here

`JwtService` uses a fixed, base64-encoded 256-bit demo secret (`openssl rand -base64 32`, so it's a genuinely random 32-byte key, not a short or guessable string). It is hardcoded as a Java constant purely so this module compiles and runs standalone with zero external configuration.

**A real system must never do this.** The signing key belongs in a secrets manager (AWS Secrets Manager, HashiCorp Vault, GCP Secret Manager) or an environment variable injected at deploy time, loaded once at startup -- never committed to source control. Anyone who reads this key out of the repo or a compiled jar can forge a validly-signed token for any user, for as long as that key stays in use. This is the "key leakage is catastrophic" pitfall: a leaked HS256 secret is worse than a leaked password, because it lets an attacker mint arbitrarily many valid credentials silently, undetectable until the key is rotated -- and rotating it invalidates every currently-issued token, including legitimate ones.

## The honest limitation: JWTs can't be easily revoked

This is the central tradeoff this module exists to demonstrate. Once `/auth/login` issues a token, that token is valid for its full 15-minute lifetime **purely because its signature checks out** -- there is no database row, no session store, nothing server-side to delete. If a user clicks "log out" in a client app, the client can (and should) discard the token locally, but the token itself doesn't know it's been "logged out": anyone who captured a copy of it (e.g. via XSS, a compromised proxy log, or a malicious browser extension) can keep using it against `/api/profile` until the `exp` claim passes, full stop.

This module deliberately does **not** implement a workaround, so the limitation is visible rather than glossed over. Real systems mitigate it with:
- **Short-lived access tokens** (this module already uses 15 minutes, which is realistic) paired with a separately revocable refresh token, so the exposure window after a compromise or logout is naturally small.
- A **server-side denylist** (e.g. Redis, keyed by a `jti` claim this module doesn't include) of explicitly revoked token IDs, checked in addition to signature validation -- at which point you've reintroduced a server-side state lookup on every request, eroding the main reason to use JWTs in the first place.

Contrast this with `session-authentication`'s `POST /auth/logout`, which deletes the server-side session record immediately -- genuine, instant revocation, with no extra infrastructure required.

## Runtime-verified behavior

Started with `mvn -o spring-boot:run` on port 9996 and driven with real `curl` calls (see `curl.sh`):

| Step | Call | Result |
|---|---|---|
| a | `GET /api/profile` with no `Authorization` header | `403` (Spring Security's default entry point when no `formLogin`/`httpBasic` is configured returns 403, not a redirect) |
| b | `POST /auth/login` with `alice`/`alice123` | `200` with a real three-part JWT string in the body |
| c | `GET /api/profile` with that token in `Authorization: Bearer ...` | `200` with `{"username":"alice"}` |
| d | `GET /api/profile` with the same token, last character altered (tampered signature) | `403` -- `JwtAuthenticationFilter` catches the `SignatureException`, clears the context, and the request falls through to the same unauthenticated rejection as (a) |
| d2 | `GET /api/profile` with a garbage, non-JWT-shaped `Authorization` value | `403` -- `MalformedJwtException`, same handling |

## Run it yourself

```bash
mvn spring-boot:run
```

Then, in another terminal:

```bash
./curl.sh
```
