package com.codivora.education.rediscache;

import java.time.Duration;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class RateLimiterService {

  private final StringRedisTemplate redisTemplate;

  public RateLimiterService(StringRedisTemplate redisTemplate) {
    this.redisTemplate = redisTemplate;
  }

  public boolean isAllowed(String clientId, int maxRequests, Duration window) {
    String key = "rate-limit:" + clientId;
    Long count = redisTemplate.opsForValue().increment(key);
    if (count != null && count == 1L) {
      redisTemplate.expire(key, window); // set TTL only on the first request in the window
    }
    return count != null && count <= maxRequests;
  }
}
