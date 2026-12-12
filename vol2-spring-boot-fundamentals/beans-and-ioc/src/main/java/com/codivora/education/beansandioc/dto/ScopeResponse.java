package com.codivora.education.beansandioc.dto;

public record ScopeResponse(
    String singletonInstanceId, String prototypeInstanceId, String requestInstanceId) {}
