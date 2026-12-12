# Authentication & Security

Companion code for Book 2, Chapter 6 ("Authentication, Authorization & Developer Tooling"), Part 1: two side-by-side Spring Boot 3.5.16 implementations of the same problem -- "prove who this request is from, on every request" -- solved by the two dominant approaches, so a reader can compare them directly rather than take the tradeoffs on faith. Each module is a standalone app under its own `pom.xml`, `application.properties`, `README.md`, and `curl.sh`, following the same convention as the rest of the curriculum.

## Runtime-Verified

| Project | Port | Demonstrates | Verified? |
|---|---|---|---|
| `jwt-authentication` | 9996 | Stateless auth: a custom `JwtAuthenticationFilter` (`OncePerRequestFilter`) validating HS256-signed bearer tokens against `SessionCreationPolicy.STATELESS`; `POST /auth/login` issuing a 15-minute JWT via `JwtService` (JJWT 0.12.6); `GET /api/profile` reading the username off `SecurityContextHolder` | **Yes.** `GET /api/profile` with no token -> `403`. `POST /auth/login` (alice/alice123) -> `200` + a real JWT. `GET /api/profile` with that token -> `200` + `{"username":"alice"}`. Same request with the token's last character flipped -> `403` (signature check fails). Same request with a garbage, non-JWT string -> `403` (malformed). |
| `session-authentication` | 9997 | Stateful auth: `SessionCreationPolicy.IF_REQUIRED` (the default), `POST /auth/login` authenticating through a real `AuthenticationManager`/`UserDetailsService` and explicitly persisting the `SecurityContext` to the `HttpSession`, `GET /api/profile` reading it back, `POST /auth/logout` calling `HttpSession#invalidate()` | **Yes.** `GET /api/profile` with no cookie -> `403`. `POST /auth/login` (bob/bob123, `curl -c cookies.txt`) -> `200` + a `JSESSIONID` cookie in the jar. `GET /api/profile` with `curl -b cookies.txt` -> `200` + `{"username":"bob"}`. `POST /auth/logout` -> `200`. `GET /api/profile` again with the *same* cookie -> `403`, proving the session was genuinely killed server-side. |

Both modules share the same three demo accounts (`alice`/`alice123`, `bob`/`bob123`, `carol`/`carol123`), so the exact same login call demonstrates two different downstream identity mechanisms.

## JWT vs. Session -- the short version

| | JWT (`jwt-authentication`) | Session (`session-authentication`) |
|---|---|---|
| Where identity lives | Entirely in the signed token the client holds | A record on the server, looked up by an opaque cookie value |
| Per-request cost | Pure computation (signature check), no server-side lookup | A lookup against the session store on every request |
| Horizontal scaling | Trivial -- any instance holding the signing key can verify any token | Needs sticky sessions or a shared store (e.g. Redis) so every instance can see every session |
| Logout / revocation | **Hard.** The token stays valid until `exp` passes, no matter what the client does, unless you maintain a denylist | **Easy and immediate.** Deleting the session record server-side revokes access on the very next request |
| CSRF exposure | Low -- nothing is attached to requests automatically; the client must deliberately set the `Authorization` header | Real -- the browser attaches the session cookie to every request automatically, so CSRF tokens are needed (disabled here only to keep the curl demo simple; see that module's README) |
| Best fit | REST APIs consumed by your own first-party mobile/SPA clients, or anywhere verification needs to happen across many independent services without a shared datastore | Single-server (or Redis-backed multi-server) first-party web apps where instant revocation and simplicity matter more than statelessness |

This mirrors the book's "Choosing the Right Approach" framework: default to sessions for a simple first-party web app (you get real revocation and simplicity for free), and reach for JWTs only once you actually have the distributed-systems problem they solve -- adopting JWTs "because they're modern" in a single-server monolith just trades away easy revocation for no real benefit.

## Notes on the build

- Both modules add `spring-boot-starter-security`; `jwt-authentication` additionally adds `io.jsonwebtoken:jjwt-api`/`jjwt-impl`/`jjwt-jackson` version `0.12.6` (confirmed via web search to be a real, current JJWT release using the modern fluent builder API -- `jjwt-impl`/`jjwt-jackson` are `runtime`-scoped, matching JJWT's own recommended dependency shape).
- `spring-boot-starter-security` was not pre-cached in this sandbox's local `.m2` repository and had to be fetched from Maven Central once (`mvn compile`, non-offline); it's cached now, so `mvn -o compile` at this directory's root builds both modules offline afterward.
- Each module was actually started with `mvn -o spring-boot:run`, driven end-to-end with its own `curl.sh`, and killed before the next module started -- nothing above is a paper verification.
