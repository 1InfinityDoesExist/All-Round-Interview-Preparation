package com.codivora.education.anticorruptionlayerpattern.domain;

/**
 * The only interface application code (see the controller) depends on. It is implemented
 * exclusively by the Anti-Corruption Layer ({@code PaymentAdapter}) — callers have no idea a legacy
 * system, or any particular external system at all, is involved.
 */
public interface PaymentGatewayClient {

  PaymentResult getPayment(String paymentId);
}
