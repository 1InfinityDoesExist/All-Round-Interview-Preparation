package com.codivora.education.autoconfiguration.dto;

public record ConfigDemoResponse(
    String greeting,
    String activeGreetingStyle,
    String notificationFromAddress,
    int notificationRetryAttempts) {}
