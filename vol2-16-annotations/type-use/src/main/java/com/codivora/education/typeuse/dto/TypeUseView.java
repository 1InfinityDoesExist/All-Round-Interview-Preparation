package com.codivora.education.typeuse.dto;

import java.util.List;

public record TypeUseView(
    String field,
    String genericSignature,
    boolean fieldDeclarationAnnotated,
    boolean containerTypeAnnotated,
    boolean elementTypeAnnotated,
    String containerType,
    String elementType,
    List<String> values,
    List<String> rules) {}
