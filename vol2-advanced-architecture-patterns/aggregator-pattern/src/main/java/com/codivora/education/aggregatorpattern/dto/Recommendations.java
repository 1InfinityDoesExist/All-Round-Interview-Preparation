package com.codivora.education.aggregatorpattern.dto;

import java.util.List;

public record Recommendations(
    Long userId, List<String> recommendedProducts, long simulatedLatencyMs) {}
