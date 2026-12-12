package com.codivora.education.enumfeatures.dto;

import java.util.List;
import java.util.Map;

public record EnumFeatureView(
    String persistedName,
    String displayText,
    int explicitCode,
    String switchAction,
    int operationResult,
    String operationRuntimeClass,
    Map<String, String> labels,
    List<String> openStatuses,
    boolean referenceAndValueEqualityAgree,
    boolean valuesReturnsFreshArray,
    String ordinalRule) {}
