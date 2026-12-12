package com.codivora.education.retentionannotations.dto;

import java.util.List;

public record RetentionView(List<RetentionPolicyView> policies, String conclusion) {}
