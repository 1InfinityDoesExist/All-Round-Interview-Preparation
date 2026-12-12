package com.codivora.education.memoryinspector.dto;

public record MemoryUsageView(
    long initialBytes, long usedBytes, long committedBytes, long maximumBytes) {}
