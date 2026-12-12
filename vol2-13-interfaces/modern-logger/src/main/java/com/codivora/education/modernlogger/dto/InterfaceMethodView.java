package com.codivora.education.modernlogger.dto;

public record InterfaceMethodView(
    String name,
    String visibility,
    boolean abstractMethod,
    boolean defaultMethod,
    boolean staticMethod) {}
