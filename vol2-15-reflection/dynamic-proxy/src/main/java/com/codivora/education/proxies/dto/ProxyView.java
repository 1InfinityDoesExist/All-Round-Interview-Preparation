package com.codivora.education.proxies.dto;

import java.util.List;

public record ProxyView(
    String proxyClass,
    boolean runtimeProxyClass,
    List<String> events,
    String targetResult,
    String targetFailure,
    String mechanism) {}
