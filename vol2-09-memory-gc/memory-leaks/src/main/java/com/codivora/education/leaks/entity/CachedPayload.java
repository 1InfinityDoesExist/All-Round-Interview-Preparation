package com.codivora.education.leaks.entity;

import java.time.Instant;

public record CachedPayload(String key, byte[] content, Instant retainedAt) {
  public int sizeBytes() {
    return content.length;
  }
}
