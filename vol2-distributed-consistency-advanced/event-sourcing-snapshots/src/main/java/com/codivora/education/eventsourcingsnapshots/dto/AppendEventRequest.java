package com.codivora.education.eventsourcingsnapshots.dto;

import java.math.BigDecimal;

/**
 * {@code amount} carries its own sign: a debit like "LaptopPurchased" is posted as a negative
 * amount, a credit like "SalaryReceived" as a positive one.
 */
public record AppendEventRequest(String eventType, BigDecimal amount) {}
