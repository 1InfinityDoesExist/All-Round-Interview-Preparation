package com.codivora.education.concurrentcollections.dto;

import java.util.List;

public record ConcurrentCollectionsView(
    int submittedIncrements,
    int atomicCounterValue,
    int valueFactoryCalls,
    List<String> copyOnWriteIteratorSnapshot,
    List<String> copyOnWriteCurrentValues,
    boolean firstQueueOfferAccepted,
    boolean secondQueueOfferAccepted,
    int boundedQueueRemainingCapacity,
    List<String> rules) {}
