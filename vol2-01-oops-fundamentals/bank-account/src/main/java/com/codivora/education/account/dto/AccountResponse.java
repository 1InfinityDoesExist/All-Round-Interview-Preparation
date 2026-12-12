package com.codivora.education.account.dto;

import java.math.BigDecimal;

public record AccountResponse(String owner, BigDecimal balance) {}
