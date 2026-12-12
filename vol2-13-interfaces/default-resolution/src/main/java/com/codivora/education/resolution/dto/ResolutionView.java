package com.codivora.education.resolution.dto;

public record ResolutionView(
    String classWins,
    String mostSpecificInterfaceWins,
    String explicitOverrideResolvesTie,
    String precedence) {}
