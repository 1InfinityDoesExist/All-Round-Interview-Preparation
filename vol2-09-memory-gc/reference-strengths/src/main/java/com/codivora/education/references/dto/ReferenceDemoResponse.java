package com.codivora.education.references.dto;

public record ReferenceDemoResponse(
    boolean strongReferenceCanReadValue,
    boolean softReferenceInitiallyCanReadValue,
    boolean softReferenceAfterExplicitClearCanReadValue,
    boolean weakReferenceInitiallyCanReadValue,
    boolean weakReferenceAfterExplicitClearCanReadValue,
    boolean weakReferenceObservedOnQueue,
    boolean phantomGetAlwaysReturnsNull,
    boolean phantomReferenceObservedOnQueue,
    String collectionTiming) {}
