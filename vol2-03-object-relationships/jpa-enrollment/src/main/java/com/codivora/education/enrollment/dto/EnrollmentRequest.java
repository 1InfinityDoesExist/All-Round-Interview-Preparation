package com.codivora.education.enrollment.dto;

import java.util.List;

public record EnrollmentRequest(String student, List<String> courses) {}
