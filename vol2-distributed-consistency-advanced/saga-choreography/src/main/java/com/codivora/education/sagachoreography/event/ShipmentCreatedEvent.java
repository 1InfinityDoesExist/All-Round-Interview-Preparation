package com.codivora.education.sagachoreography.event;

/** Published by {@code ShippingService} after it reacts to {@link PaymentChargedEvent}. */
public record ShipmentCreatedEvent(String orderId) {}
