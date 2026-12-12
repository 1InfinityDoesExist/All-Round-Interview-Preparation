package com.codivora.education.enrollment.service;

import com.codivora.education.enrollment.dto.CourseResponse;
import com.codivora.education.enrollment.dto.EnrollmentRequest;
import com.codivora.education.enrollment.dto.EnrollmentResponse;
import com.codivora.education.enrollment.entity.Course;
import com.codivora.education.enrollment.entity.Student;
import com.codivora.education.enrollment.repository.CourseRepository;
import com.codivora.education.enrollment.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EnrollmentService {
  private final StudentRepository students;
  private final CourseRepository courses;

  public EnrollmentService(StudentRepository students, CourseRepository courses) {
    this.students = students;
    this.courses = courses;
  }

  @Transactional
  public EnrollmentResponse enroll(EnrollmentRequest request) {
    Student student = new Student(request.student());
    request.courses().stream().map(Course::new).map(courses::save).forEach(student::enroll);
    Student saved = students.save(student);
    return new EnrollmentResponse(
        saved.getId(),
        saved.getName(),
        saved.getCourses().stream()
            .map(course -> new CourseResponse(course.getId(), course.getTitle()))
            .toList());
  }
}
