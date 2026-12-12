package com.codivora.education.sagachoreography.event;

import java.math.BigDecimal;

/**
 * Published by {@code PaymentService} after it reacts to {@link InventoryReservedEvent} and the
 * charge succeeds.
 */
public record PaymentChargedEvent(String orderId, BigDecimal amount) {}
