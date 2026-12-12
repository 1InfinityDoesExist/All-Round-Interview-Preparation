package com.codivora.education.pillars.dto;

import java.math.BigDecimal;

public record PaymentRequest(String method, String credential, BigDecimal amount) {}
