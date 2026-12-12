package com.codivora.education.sagapattern.dto;

import java.math.BigDecimal;

/**
 * amount > 1000 is deliberately treated as a "declined card" by PaymentService, so you can trigger
 * the compensation path just by posting a large amount.
 */
public record CheckoutRequest(String customerId, BigDecimal amount) {}
