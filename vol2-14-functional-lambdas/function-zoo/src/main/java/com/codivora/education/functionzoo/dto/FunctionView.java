package com.codivora.education.functionzoo.dto;

import java.util.List;

public record FunctionView(
    List<String> transformed,
    List<String> consumed,
    List<Integer> primitiveLengths,
    String suppliedSummary,
    String composition) {}
