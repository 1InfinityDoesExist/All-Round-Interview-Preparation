package com.codivora.education.distributedcachepattern.dto;

import java.math.BigDecimal;

/**
 * {@code result} is "HIT" (the owning partition already had it) or "MISS" (fell through to the
 * database and populated the owning partition). {@code servedByPartition} is which simulated cache
 * node owns this key — present so a caller can literally see the sharding decision, not just trust
 * it happened.
 */
public record ProductCacheResponse(
    Long id, String name, BigDecimal price, String result, String servedByPartition) {}
