package com.codivora.education.leaks.dto;

public record RetentionResult(
    String pattern,
    String key,
    String action,
    long retainedObjects,
    long retainedBytes,
    String reachability) {}
