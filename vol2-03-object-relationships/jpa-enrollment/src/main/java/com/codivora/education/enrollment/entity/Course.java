package com.codivora.education.enrollment.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Course {
  @Id @GeneratedValue private Long id;
  private String title;

  @ManyToMany(mappedBy = "courses")
  private final Set<Student> students = new HashSet<>();

  protected Course() {}

  public Course(String title) {
    this.title = title;
  }

  public void addStudent(Student student) {
    students.add(student);
  }

  public Long getId() {
    return id;
  }

  public String getTitle() {
    return title;
  }
}
