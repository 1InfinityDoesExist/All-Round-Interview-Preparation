package com.codivora.education.targettyping.dto;

public record TargetTypingView(
    String primitiveOverload,
    String boxedOverload,
    String ambiguousSource,
    String primitiveCastSource,
    String boxedCastSource,
    String rule) {}
