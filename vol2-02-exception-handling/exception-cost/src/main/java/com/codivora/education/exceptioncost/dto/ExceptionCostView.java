package com.codivora.education.exceptioncost.dto;

import java.util.List;

public record ExceptionCostView(
    int sampleSize,
    int normalStackDepth,
    int signalStackDepth,
    long normalNanosPerConstruction,
    long signalNanosPerConstruction,
    String disclaimer,
    List<String> notes) {}
