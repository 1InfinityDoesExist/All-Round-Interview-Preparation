package com.codivora.education.failoverpattern.service;

/** What either the primary or the secondary hands back to the {@code FailoverRouter}. */
public record ServiceReply(String servedBy, String requestId, String message) {}
