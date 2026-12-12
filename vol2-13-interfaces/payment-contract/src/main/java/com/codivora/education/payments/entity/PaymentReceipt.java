package com.codivora.education.payments.entity;

import java.math.BigDecimal;

public record PaymentReceipt(String provider, BigDecimal amount, String status) {}
