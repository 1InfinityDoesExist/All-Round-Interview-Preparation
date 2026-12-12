package com.codivora.education.immutableclass.dto;

import java.util.List;

public record ImmutabilityView(
    List<String> brokenAfterInputMutation,
    List<String> brokenAfterAccessorMutation,
    List<String> immutableAfterInputMutation,
    String immutableAccessorMutation,
    List<String> immutableFinalState,
    String recipe) {}
