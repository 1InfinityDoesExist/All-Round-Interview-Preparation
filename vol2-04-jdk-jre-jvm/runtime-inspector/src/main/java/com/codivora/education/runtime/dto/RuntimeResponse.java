package com.codivora.education.runtime.dto;

import java.util.List;
import java.util.Map;

public record RuntimeResponse(
    Map<String, String> platform,
    Map<String, String> loaders,
    Map<String, Long> heap,
    List<String> memoryPools) {}
