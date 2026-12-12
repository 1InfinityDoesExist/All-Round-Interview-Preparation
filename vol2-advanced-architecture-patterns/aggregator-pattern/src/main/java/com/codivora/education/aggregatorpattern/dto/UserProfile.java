package com.codivora.education.aggregatorpattern.dto;

/**
 * {@code simulatedLatencyMs} is only present so the demo can prove the parallel-vs-sequential math
 * below (see {@code DashboardAggregatorService}) — a real UserProfile DTO wouldn't carry it.
 */
public record UserProfile(Long userId, String name, String email, long simulatedLatencyMs) {}
