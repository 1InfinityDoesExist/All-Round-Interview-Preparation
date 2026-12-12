package com.codivora.education.sagachoreography.event;

import java.math.BigDecimal;

/**
 * Published by {@code PaymentService} after it reacts to {@link InventoryReservedEvent} and the
 * charge is declined. This is the failure branch's starting event — nothing "calls" a compensation
 * method; the compensation chain exists only because {@code InventoryService} independently chose
 * to listen for this event.
 */
public record PaymentFailedEvent(String orderId, BigDecimal amount, String reason) {}
