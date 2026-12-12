package com.codivora.education.enrollment.controller;

import com.codivora.education.enrollment.dto.EnrollmentRequest;
import com.codivora.education.enrollment.dto.EnrollmentResponse;
import com.codivora.education.enrollment.service.EnrollmentService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/enrollments")
public class EnrollmentController {
  private final EnrollmentService service;

  public EnrollmentController(EnrollmentService service) {
    this.service = service;
  }

  @PostMapping
  public EnrollmentResponse enroll(@RequestBody EnrollmentRequest request) {
    return service.enroll(request);
  }
}
