package com.codivora.education.generictypes.dto;

public record GenericValueView(
    String declaredType, Object value, String runtimeValueType, String compileTimeGuarantee) {}
