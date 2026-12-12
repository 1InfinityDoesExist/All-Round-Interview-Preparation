package com.codivora.education.idempotencypattern.dto;

import java.math.BigDecimal;

/**
 * {@code replayed=true} means this response was NOT freshly charged — it's the stored result of an
 * identical, earlier request with the same Idempotency-Key.
 */
public record ChargeResponse(
    Long paymentId, String customerId, BigDecimal amount, boolean replayed) {}
