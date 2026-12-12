package com.codivora.education.outboxpattern.dto;

import java.math.BigDecimal;

public record CreateOrderRequest(String customerId, BigDecimal amount) {}
