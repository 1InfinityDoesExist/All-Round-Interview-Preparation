package com.codivora.education.capture.dto;

public record CaptureView(
    int lambdaPrimitiveSnapshot,
    int localClassPrimitiveSnapshot,
    int objectValueBeforeMutation,
    int objectValueAfterMutation,
    String legalCaptureSource,
    String rejectedCaptureSource,
    String rule) {}
