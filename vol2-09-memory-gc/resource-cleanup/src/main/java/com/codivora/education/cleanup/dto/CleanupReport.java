package com.codivora.education.cleanup.dto;

public record CleanupReport(
    String scenario,
    String useBeforeCleanup,
    boolean closedAfterCleanup,
    int cleanupExecutions,
    String useAfterCleanup,
    String guarantee) {}
