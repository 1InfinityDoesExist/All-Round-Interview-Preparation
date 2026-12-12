package com.codivora.education.ratelimiter.dto;

public record RateLimitResponse(
    String clientId, boolean allowed, long remainingTokens, String message) {}
