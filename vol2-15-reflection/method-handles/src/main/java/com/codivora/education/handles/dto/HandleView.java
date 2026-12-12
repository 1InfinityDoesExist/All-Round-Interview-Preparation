package com.codivora.education.handles.dto;

public record HandleView(
    String directResult,
    String reflectionResult,
    String methodHandleResult,
    String varHandleRead,
    String resolvedMethodType,
    String rule) {}
