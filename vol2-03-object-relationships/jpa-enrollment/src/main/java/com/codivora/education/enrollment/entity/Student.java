package com.codivora.education.enrollment.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Student {
  @Id @GeneratedValue private Long id;
  private String name;

  @ManyToMany
  @JoinTable(
      name = "student_course",
      joinColumns = @JoinColumn(name = "student_id"),
      inverseJoinColumns = @JoinColumn(name = "course_id"))
  private final Set<Course> courses = new HashSet<>();

  protected Student() {}

  public Student(String name) {
    this.name = name;
  }

  public void enroll(Course course) {
    courses.add(course);
    course.addStudent(this);
  }

  public Long getId() {
    return id;
  }

  public String getName() {
    return name;
  }

  public Set<Course> getCourses() {
    return Set.copyOf(courses);
  }
}
