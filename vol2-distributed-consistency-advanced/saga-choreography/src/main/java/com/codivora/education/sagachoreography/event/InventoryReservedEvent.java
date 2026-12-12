package com.codivora.education.sagachoreography.event;

import java.math.BigDecimal;

/** Published by {@code InventoryService} after it reacts to {@link OrderPlacedEvent}. */
public record InventoryReservedEvent(String orderId, BigDecimal amount) {}
