package com.codivora.education.ratelimiter.service;

import com.codivora.education.ratelimiter.TokenBucket;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Service;

/**
 * Keeps one independent {@link TokenBucket} per caller id, so one noisy client's throttling never
 * affects another client's remaining quota.
 */
@Service
public class RateLimiterService {
  private static final long BUCKET_CAPACITY = 5;
  private static final double REFILL_TOKENS_PER_SECOND = 1.0;

  private final Map<String, TokenBucket> buckets = new ConcurrentHashMap<>();

  public boolean allowRequest(String clientId) {
    TokenBucket bucket =
        buckets.computeIfAbsent(
            clientId, id -> new TokenBucket(BUCKET_CAPACITY, REFILL_TOKENS_PER_SECOND));
    return bucket.tryConsume();
  }

  public long remainingTokens(String clientId) {
    TokenBucket bucket = buckets.get(clientId);
    return bucket == null ? BUCKET_CAPACITY : bucket.getAvailableTokens();
  }
}
