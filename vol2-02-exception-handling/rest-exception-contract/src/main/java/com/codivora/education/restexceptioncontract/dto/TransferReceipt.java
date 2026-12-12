package com.codivora.education.restexceptioncontract.dto;

import java.math.BigDecimal;

public record TransferReceipt(
    String accountId, BigDecimal amount, BigDecimal remainingBalance, String status) {}
