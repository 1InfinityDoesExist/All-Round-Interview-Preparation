package com.codivora.education.listbehavior.dto;

import java.util.List;

public record ListBehaviorView(
    String declaredContract,
    String runtimeImplementation,
    List<Integer> afterRemoveByIndex,
    List<Integer> afterRemoveByValue,
    String fixedSizeAddFailure,
    List<String> unmodifiableViewAfterBackingMutation,
    List<String> immutableCopyAfterBackingMutation,
    List<String> rules) {}
