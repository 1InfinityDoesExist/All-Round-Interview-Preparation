package com.codivora.education.pillars.dto;

import java.math.BigDecimal;

public record PaymentResponse(String method, BigDecimal amount, String credential, String status) {}
