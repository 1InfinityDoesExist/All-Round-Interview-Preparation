package com.codivora.education.memoryinspector.dto;

public record MemoryRegionView(
    String name, String location, String contents, String managedBy, String exhaustionSignal) {}
