package com.codivora.education.sagachoreography.event;

/**
 * Published by {@code InventoryService} after it reacts to {@link PaymentFailedEvent} — the
 * compensating counterpart to {@link InventoryReservedEvent}.
 */
public record InventoryReleasedEvent(String orderId) {}
