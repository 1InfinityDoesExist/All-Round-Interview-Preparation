package com.codivora.education.bluegreendeployment.service;

public record VersionedResponse(
    String version, String environment, String requestId, String message) {}
