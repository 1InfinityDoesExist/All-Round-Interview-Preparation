package com.codivora.education.deeprecord.dto;

import java.util.List;

public record RecordImmutabilityView(
    List<String> shallowAfterInputMutation,
    List<String> shallowAfterAccessorMutation,
    List<String> deepAfterInputMutation,
    String deepAccessorMutation,
    List<String> deepFinalState,
    String rule) {}
