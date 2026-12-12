package com.codivora.education.ranges.dto;

public record RangeView(
    int lower,
    int upper,
    int width,
    String generatedText,
    boolean record,
    boolean finalType,
    String constructorRule) {}
