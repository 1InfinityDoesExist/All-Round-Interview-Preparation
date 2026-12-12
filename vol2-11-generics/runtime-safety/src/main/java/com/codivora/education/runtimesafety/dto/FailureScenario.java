package com.codivora.education.runtimesafety.dto;

public record FailureScenario(
    String scenario, String runtimeFailure, String unsafeMechanism, String typeSafeAlternative) {}
