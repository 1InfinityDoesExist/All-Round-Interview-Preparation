package com.codivora.education.runtimesafety.dto;

public record RuntimeSafetyView(
    FailureScenario rawType,
    FailureScenario covariantArray,
    FailureScenario heapPollution,
    String conclusion) {}
