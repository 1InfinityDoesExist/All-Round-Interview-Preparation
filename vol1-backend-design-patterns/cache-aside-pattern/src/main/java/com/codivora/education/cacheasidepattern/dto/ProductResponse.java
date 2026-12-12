package com.codivora.education.cacheasidepattern.dto;

import java.math.BigDecimal;

/**
 * {@code source} is "cache" or "database" so a caller can literally see whether this particular
 * request was a cache hit or a cache miss.
 */
public record ProductResponse(Long id, String name, BigDecimal price, String source) {}
