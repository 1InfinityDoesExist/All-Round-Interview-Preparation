package com.codivora.education.sam.dto;

import java.util.List;

public record SamView(
    int result,
    int realAbstractMethodCount,
    List<String> declaredAbstractMethods,
    List<String> excludedObjectMethods,
    String lambdaRuntimeClass,
    String rule) {}
