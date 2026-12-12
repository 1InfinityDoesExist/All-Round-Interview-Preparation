package com.codivora.education.jit.dto;

public record JitRunResponse(
    String compiler,
    boolean monitoringSupported,
    long iterations,
    long elapsedNanoseconds,
    long compilationTimeBeforeMilliseconds,
    long compilationTimeAfterMilliseconds,
    long checksum,
    String interpretation) {}
