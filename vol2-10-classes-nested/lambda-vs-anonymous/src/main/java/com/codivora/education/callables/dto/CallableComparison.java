package com.codivora.education.callables.dto;

public record CallableComparison(
    ImplementationView lambda,
    ImplementationView anonymousClass,
    String bytecodeMechanism,
    String conclusion) {}
