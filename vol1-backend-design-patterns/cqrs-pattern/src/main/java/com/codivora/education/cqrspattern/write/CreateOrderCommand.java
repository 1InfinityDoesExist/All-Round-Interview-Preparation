package com.codivora.education.cqrspattern.write;

import java.math.BigDecimal;

public record CreateOrderCommand(String customerId, String itemDescription, BigDecimal amount) {}
