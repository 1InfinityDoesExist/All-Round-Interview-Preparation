package com.codivora.education.retentionannotations.dto;

public record RetentionPolicyView(
    String policy, boolean reflectionVisible, String survivesUntil, String intendedReader) {}
