package com.codivora.education.timing.dto;

public record TimedInvocationView(
    String method,
    String annotationLabel,
    Object result,
    long elapsedNanoseconds,
    boolean runtimeVisible,
    String readerRule) {}
