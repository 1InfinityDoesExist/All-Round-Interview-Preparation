package com.codivora.education.methodrefs.dto;

public record MethodReferenceView(
    String kind,
    String referenceForm,
    String equivalentLambda,
    String result,
    String receiverRule) {}
