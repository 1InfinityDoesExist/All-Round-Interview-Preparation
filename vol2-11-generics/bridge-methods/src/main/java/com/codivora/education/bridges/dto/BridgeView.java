package com.codivora.education.bridges.dto;

import java.util.List;

public record BridgeView(
    List<MethodView> setMethods,
    String typedCallResult,
    String rawCallFailure,
    String dispatchPath) {}
