# Redis Cache

Real Redis integration: declarative cache-aside via `@Cacheable`/`@CacheEvict` (`UserService`, backed by a `RedisCacheManager` with a 30-minute TTL), plus a `StringRedisTemplate`-based atomic rate limiter (`INCR` + `EXPIRE`). This is the real-infrastructure version; a companion module elsewhere in the curriculum already covers an in-memory cache stand-in.

**This module requires a local Redis server on `localhost:6379` to actually run** -- e.g.:

```bash
docker run -p 6379:6379 redis
```

The code is correct and complete but was **verified by compilation only** (`mvn compile`), not by running it end-to-end -- this sandbox has no Redis server available.

Run (once Redis is up):

```bash
mvn spring-boot:run
```
