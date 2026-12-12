package com.codivora.education.dependencyinjection.dto;

public record GreetingResponse(
    String constructorInjected, String setterInjected, String fieldInjected) {}
