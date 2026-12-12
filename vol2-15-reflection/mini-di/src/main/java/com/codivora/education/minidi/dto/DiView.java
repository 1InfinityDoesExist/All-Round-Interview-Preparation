package com.codivora.education.minidi.dto;

import java.util.List;

public record DiView(
    String requestedType,
    String result,
    List<String> cachedTypes,
    String selectedConstructor,
    String algorithm) {}
