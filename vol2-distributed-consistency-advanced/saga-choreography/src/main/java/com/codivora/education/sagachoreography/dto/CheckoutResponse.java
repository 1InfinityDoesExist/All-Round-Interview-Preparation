package com.codivora.education.sagachoreography.dto;

/**
 * Deliberately minimal — unlike the orchestrator's {@code SagaResult}, which hands back the
 * complete log in the very same response, choreography has no single object holding that story. You
 * have to ask again, separately, via GET /orders/{id}.
 */
public record CheckoutResponse(String orderId) {}
