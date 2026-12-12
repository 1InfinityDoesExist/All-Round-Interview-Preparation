package com.codivora.education.jpaorder.dto;

import java.util.List;

public record CreateOrderRequest(List<String> products) {}
