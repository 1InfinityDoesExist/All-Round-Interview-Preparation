package com.codivora.education.memoryinspector.dto;

public record BufferPoolView(String name, long buffers, long usedBytes, long capacityBytes) {}
