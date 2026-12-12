package com.codivora.education.outboxpattern.dto;

import java.math.BigDecimal;

public record OrderResponse(Long id, String customerId, BigDecimal amount) {}
