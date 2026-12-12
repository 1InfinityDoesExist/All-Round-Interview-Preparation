package com.codivora.education.leaks.repository;

import com.codivora.education.leaks.entity.CachedPayload;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.springframework.stereotype.Repository;

@Repository
public class InMemoryPayloadRepository {
  private static final ConcurrentMap<String, CachedPayload> PAYLOADS = new ConcurrentHashMap<>();

  public CachedPayload save(CachedPayload payload) {
    PAYLOADS.put(payload.key(), payload);
    return payload;
  }

  public Optional<CachedPayload> delete(String key) {
    return Optional.ofNullable(PAYLOADS.remove(key));
  }

  public int count() {
    return PAYLOADS.size();
  }

  public long retainedBytes() {
    return PAYLOADS.values().stream().mapToLong(CachedPayload::sizeBytes).sum();
  }
}
