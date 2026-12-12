package com.codivora.education.enrollment.repository;

import com.codivora.education.enrollment.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {}
