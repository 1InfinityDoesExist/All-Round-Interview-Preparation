package com.codivora.education.nestedkinds.dto;

import java.util.List;

public record NestedKindView(
    String kind,
    String className,
    boolean memberClass,
    boolean localClass,
    boolean anonymousClass,
    boolean requiresOuterInstance,
    List<String> syntheticFields,
    String behavior) {}
