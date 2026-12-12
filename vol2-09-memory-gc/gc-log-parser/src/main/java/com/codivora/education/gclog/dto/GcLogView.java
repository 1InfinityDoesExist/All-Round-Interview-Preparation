package com.codivora.education.gclog.dto;

public record GcLogView(
    double uptimeSeconds,
    String level,
    long collectionId,
    String event,
    long memoryBeforeBytes,
    long memoryAfterBytes,
    long reclaimedBytes,
    long capacityBytes,
    Double pauseMilliseconds,
    boolean reducedUsedMemory) {}
