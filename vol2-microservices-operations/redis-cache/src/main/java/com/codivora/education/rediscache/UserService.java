package com.codivora.education.rediscache;

import java.util.concurrent.atomic.AtomicInteger;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

/**
 * Simulates a slow "database" lookup (counted so cache hits vs. misses are observable) behind
 * Redis-backed declarative caching (cache-aside, via {@code @Cacheable}/{@code @CacheEvict}).
 */
@Service
public class UserService {

  private final AtomicInteger databaseHits = new AtomicInteger(0);

  @Cacheable(value = "users", key = "#id")
  public User getUserById(Long id) {
    databaseHits.incrementAndGet(); // only increments on a cache MISS
    return new User(id, "User-" + id);
  }

  @CacheEvict(value = "users", key = "#id")
  public void invalidate(Long id) {
    // no-op body: @CacheEvict does the work of removing the stale entry
  }

  public int databaseHitCount() {
    return databaseHits.get();
  }
}
