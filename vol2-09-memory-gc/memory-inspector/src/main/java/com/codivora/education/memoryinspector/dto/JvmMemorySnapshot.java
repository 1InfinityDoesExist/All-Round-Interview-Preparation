package com.codivora.education.memoryinspector.dto;

import java.time.Instant;
import java.util.List;

public record JvmMemorySnapshot(
    Instant capturedAt,
    MemoryUsageView heap,
    MemoryUsageView nonHeap,
    List<MemoryPoolView> memoryPools,
    List<BufferPoolView> bufferPools,
    int loadedClasses,
    long totalLoadedClasses,
    long unloadedClasses,
    int liveThreads,
    int peakThreads,
    int availableProcessors) {}
