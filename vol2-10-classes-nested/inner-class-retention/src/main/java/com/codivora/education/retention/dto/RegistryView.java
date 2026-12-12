package com.codivora.education.retention.dto;

import java.util.List;

public record RegistryView(
    List<HandlerView> handlers,
    long totalOuterBytesRetained,
    String unsafeReachabilityPath,
    String safeReachabilityPath) {}
