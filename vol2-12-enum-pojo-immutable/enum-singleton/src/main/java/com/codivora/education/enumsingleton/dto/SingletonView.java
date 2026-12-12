package com.codivora.education.enumsingleton.dto;

public record SingletonView(
    boolean enumIdentitySurvivesSerialization,
    String enumReflectionResult,
    boolean classSingletonBrokenByReflection,
    String enumSerializationMechanism,
    String recommendation) {}
