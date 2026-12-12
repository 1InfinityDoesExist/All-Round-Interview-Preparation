package com.codivora.education.idempotencypattern.dto;

import java.math.BigDecimal;

public record ChargeRequest(String customerId, BigDecimal amount) {}
