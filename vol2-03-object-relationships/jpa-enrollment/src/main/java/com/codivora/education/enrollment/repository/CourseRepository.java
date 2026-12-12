package com.codivora.education.enrollment.repository;

import com.codivora.education.enrollment.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {}
