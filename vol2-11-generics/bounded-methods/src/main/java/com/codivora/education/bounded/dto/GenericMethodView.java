package com.codivora.education.bounded.dto;

public record GenericMethodView(
    String firstName,
    Integer maximumScore,
    String inferredFirstType,
    String bound,
    String emptyBehavior) {}
