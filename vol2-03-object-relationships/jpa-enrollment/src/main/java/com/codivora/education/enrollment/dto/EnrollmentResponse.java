package com.codivora.education.enrollment.dto;

import java.util.List;

public record EnrollmentResponse(long studentId, String student, List<CourseResponse> courses) {}
