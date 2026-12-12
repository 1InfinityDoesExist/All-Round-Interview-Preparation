package com.codivora.education.resourcesuppression.dto;

import java.util.List;

public record ResourceSuppressionView(
    String mode,
    List<String> events,
    String primaryFailure,
    List<String> suppressedFailures,
    boolean reverseCloseOrder,
    List<String> rules) {}
