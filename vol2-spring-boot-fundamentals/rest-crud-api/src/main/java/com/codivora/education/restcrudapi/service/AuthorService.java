package com.codivora.education.restcrudapi.service;

import com.codivora.education.restcrudapi.dto.AuthorResponse;
import com.codivora.education.restcrudapi.dto.CreateAuthorRequest;
import com.codivora.education.restcrudapi.entity.Author;
import com.codivora.education.restcrudapi.exception.AuthorNotFoundException;
import com.codivora.education.restcrudapi.repository.AuthorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthorService {
  private final AuthorRepository authorRepository;

  public AuthorService(AuthorRepository authorRepository) {
    this.authorRepository = authorRepository;
  }

  @Transactional
  public AuthorResponse create(CreateAuthorRequest request) {
    Author author = new Author(request.name(), request.email());
    return AuthorResponse.from(authorRepository.save(author));
  }

  @Transactional(readOnly = true)
  public AuthorResponse find(long id) {
    return AuthorResponse.from(findEntity(id));
  }

  Author findEntity(long id) {
    return authorRepository.findById(id).orElseThrow(() -> new AuthorNotFoundException(id));
  }
}
