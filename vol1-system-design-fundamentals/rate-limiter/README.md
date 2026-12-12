# Rate Limiter

A from-scratch **Token Bucket** rate limiter, exposed over HTTP. No Redis, no third-party
rate-limiting library — `TokenBucket` is a plain, `synchronized`, thread-safe Java class, and
`RateLimiterService` keeps one independent bucket per caller (`Map<String, TokenBucket>`), so
different clients never steal each other's quota.

Each bucket is configured with capacity `5` and a refill rate of `1` token/second, so it's easy
to demo in a terminal: fire 6+ requests back to back and watch the 6th (and beyond) get rejected,
then wait a second or two and watch tokens come back.

## How the bucket works

- Starts full: `availableTokens = capacity`.
- On every `tryConsume()` call, it first refills based on real elapsed time since the last
  check (`elapsedSeconds * refillTokensPerSecond` tokens are added, capped at `capacity`), then
  takes one token if at least one is available.
- The whole read-refill-decide-write sequence happens inside a single `synchronized` method, so
  concurrent requests for the same client can't race each other into over-consuming tokens.

## Endpoint

`GET /api/resource/{clientId}` — checks (and consumes from) the bucket belonging to `clientId`:

- **200 OK** with `{"allowed": true, ...}` if a token was available.
- **429 Too Many Requests** with `{"allowed": false, ...}` if the bucket was empty.

Run `mvn spring-boot:run`, then `./curl.sh`.
