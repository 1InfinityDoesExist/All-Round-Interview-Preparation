package com.codivora.education.restcrudapi.repository;

import com.codivora.education.restcrudapi.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {}
