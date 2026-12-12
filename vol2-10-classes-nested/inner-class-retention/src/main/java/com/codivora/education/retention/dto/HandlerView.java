package com.codivora.education.retention.dto;

import java.util.List;

public record HandlerView(
    String screenId,
    String handlerClass,
    List<String> syntheticFields,
    boolean hiddenOuterReference,
    int retainedOuterBytes,
    String behavior) {}
