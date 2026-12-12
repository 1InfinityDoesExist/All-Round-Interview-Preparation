package com.codivora.education.restexceptioncontract.dto;

import java.math.BigDecimal;

/**
 * The only shape a client ever sees for a failure. No stack trace, no exception class name, no SQL
 * - just a stable code, a safe message, the fields the client can act on, and a correlation id that
 * ties the response back to the full detail in the server log.
 */
public record ApiErrorResponse(
    String correlationId,
    int status,
    String code,
    String message,
    String accountId,
    BigDecimal shortfall,
    String remediation) {}
