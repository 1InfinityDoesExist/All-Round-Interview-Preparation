package com.codivora.education.capturelambda.dto;

import java.util.List;

public record CaptureView(
    int result,
    List<String> capturingFields,
    List<String> nonCapturingFields,
    boolean capturingClassHidden,
    boolean nonCapturingClassHidden,
    boolean capturingInstancesSame,
    boolean nonCapturingInstancesSame,
    String rejectedMutationSource,
    String identityCaveat,
    String captureRule) {}
