package com.codivora.education.sagachoreography.dto;

import java.math.BigDecimal;

/**
 * amount > 1000 is deliberately declined by PaymentService's listener — the same threshold and the
 * same "declined card" simulation the orchestration module (saga-pattern) uses, so the two
 * coordination styles can be compared on identical scenarios.
 */
public record CheckoutRequest(BigDecimal amount) {}
