package com.codivora.education.anticorruptionlayerpattern.domain;

import java.math.BigDecimal;

/**
 * The application's own clean, well-typed shape for a payment lookup. Nothing about the legacy
 * gateway's field names, units, or status codes is visible here — a real dollar amount, a real
 * boolean, a real name. This is the ONLY shape the controller (and any other application code) is
 * ever allowed to see.
 */
public record PaymentResult(String customerName, BigDecimal amountInDollars, boolean successful) {}
