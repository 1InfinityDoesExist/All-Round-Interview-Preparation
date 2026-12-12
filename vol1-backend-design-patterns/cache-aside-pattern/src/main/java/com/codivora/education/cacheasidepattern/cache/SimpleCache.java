package com.codivora.education.cacheasidepattern.cache;

import java.time.Duration;
import java.time.Instant;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Component;

/**
 * A stand-in for Redis: an in-memory, TTL-bearing key/value store. The point of this class isn't
 * the {@code ConcurrentHashMap} — it's that {@link ProductService} calls {@code get}/{@code
 * put}/{@code evict} on it explicitly, rather than letting an annotation like {@code @Cacheable}
 * hide the cache-aside mechanics. Swap this implementation for a real {@code RedisTemplate}-backed
 * one and every caller stays the same.
 */
@Component
public class SimpleCache {

  private record Entry(Object value, Instant expiresAt) {}

  private final Map<String, Entry> store = new ConcurrentHashMap<>();

  public <T> Optional<T> get(String key, Class<T> type) {
    Entry entry = store.get(key);
    if (entry == null || Instant.now().isAfter(entry.expiresAt())) {
      store.remove(key);
      return Optional.empty();
    }
    return Optional.of(type.cast(entry.value()));
  }

  public void put(String key, Object value, Duration ttl) {
    store.put(key, new Entry(value, Instant.now().plus(ttl)));
  }

  public void evict(String key) {
    store.remove(key);
  }
}
