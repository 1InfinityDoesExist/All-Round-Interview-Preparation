package com.codivora.education.nplus1buggy.dto;

import java.util.List;

public record UserOrdersResponse(long id, String name, List<OrderResponse> orders) {}
