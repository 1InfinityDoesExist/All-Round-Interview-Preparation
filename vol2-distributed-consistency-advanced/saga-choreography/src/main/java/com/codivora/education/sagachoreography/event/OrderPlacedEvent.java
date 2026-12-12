package com.codivora.education.sagachoreography.event;

import java.math.BigDecimal;

/**
 * Published by {@code OrderService} when a checkout starts. Nobody who publishes this event knows
 * or cares who — if anyone — is listening for it; that's the whole point of choreography over
 * orchestration.
 */
public record OrderPlacedEvent(String orderId, BigDecimal amount) {}
