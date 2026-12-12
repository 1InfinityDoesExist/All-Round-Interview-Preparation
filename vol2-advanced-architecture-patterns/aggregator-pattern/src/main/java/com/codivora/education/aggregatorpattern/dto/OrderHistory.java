package com.codivora.education.aggregatorpattern.dto;

import java.util.List;

public record OrderHistory(Long userId, List<String> recentOrderIds, long simulatedLatencyMs) {}
