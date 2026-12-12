package com.codivora.education.nplus1fixed.dto;

import java.util.List;

public record UserOrdersResponse(long id, String name, List<OrderResponse> orders) {}
