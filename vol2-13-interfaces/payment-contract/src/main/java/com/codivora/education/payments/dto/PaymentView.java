package com.codivora.education.payments.dto;

import java.math.BigDecimal;
import java.util.List;

public record PaymentView(
    String selectedContractImplementation,
    String provider,
    BigDecimal amount,
    String status,
    List<String> availableTypes,
    String dependencyRule) {}
