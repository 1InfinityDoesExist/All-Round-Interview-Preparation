package com.codivora.education.restcrudapi.repository;

import com.codivora.education.restcrudapi.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorRepository extends JpaRepository<Author, Long> {}
