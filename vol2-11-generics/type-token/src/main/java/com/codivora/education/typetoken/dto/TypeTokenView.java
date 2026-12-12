package com.codivora.education.typetoken.dto;

import java.util.List;

public record TypeTokenView(
    String simpleClassToken,
    String recoveredParameterizedType,
    String rawType,
    List<String> actualTypeArguments,
    boolean anonymousSubclass,
    String metadataSource) {}
