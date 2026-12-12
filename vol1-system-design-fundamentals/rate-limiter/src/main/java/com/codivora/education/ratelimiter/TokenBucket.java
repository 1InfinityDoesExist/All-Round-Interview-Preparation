package com.codivora.education.ratelimiter;

/**
 * A textbook token bucket: holds up to {@code capacity} tokens, refills at a steady {@code
 * refillTokensPerSecond} rate based on wall-clock elapsed time, and lets a caller through only if a
 * whole token is available at the moment it asks.
 *
 * <p>All state is guarded by {@code synchronized} methods, so a single bucket instance is safe to
 * share across concurrent request threads.
 */
public class TokenBucket {
  private final long capacity;
  private final double refillTokensPerSecond;
  private double availableTokens;
  private long lastRefillTimestampNanos;

  public TokenBucket(long capacity, double refillTokensPerSecond) {
    if (capacity <= 0) {
      throw new IllegalArgumentException("capacity must be positive");
    }
    if (refillTokensPerSecond <= 0) {
      throw new IllegalArgumentException("refillTokensPerSecond must be positive");
    }
    this.capacity = capacity;
    this.refillTokensPerSecond = refillTokensPerSecond;
    this.availableTokens = capacity;
    this.lastRefillTimestampNanos = System.nanoTime();
  }

  /**
   * Refills the bucket for elapsed time, then attempts to take one token.
   *
   * @return true if a token was available and has been consumed, false if the bucket was empty
   */
  public synchronized boolean tryConsume() {
    refill();
    if (availableTokens >= 1.0) {
      availableTokens -= 1.0;
      return true;
    }
    return false;
  }

  /** Number of whole tokens currently sitting in the bucket, after applying any pending refill. */
  public synchronized long getAvailableTokens() {
    refill();
    return (long) availableTokens;
  }

  private void refill() {
    long now = System.nanoTime();
    double elapsedSeconds = (now - lastRefillTimestampNanos) / 1_000_000_000.0;
    if (elapsedSeconds <= 0) {
      return;
    }
    double tokensToAdd = elapsedSeconds * refillTokensPerSecond;
    availableTokens = Math.min(capacity, availableTokens + tokensToAdd);
    lastRefillTimestampNanos = now;
  }
}
