package com.codivora.education.leaks.dto;

public record LeakStatus(
    int cachedPayloads, long cachedBytes, int registeredListeners, String leakRule, String fix) {}
