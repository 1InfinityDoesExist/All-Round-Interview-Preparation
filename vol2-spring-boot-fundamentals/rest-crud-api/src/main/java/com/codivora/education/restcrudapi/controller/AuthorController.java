package com.codivora.education.restcrudapi.controller;

import com.codivora.education.restcrudapi.dto.AuthorResponse;
import com.codivora.education.restcrudapi.dto.CreateAuthorRequest;
import com.codivora.education.restcrudapi.service.AuthorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/authors")
public class AuthorController {
  private final AuthorService authorService;

  public AuthorController(AuthorService authorService) {
    this.authorService = authorService;
  }

  @PostMapping
  public ResponseEntity<AuthorResponse> create(@Valid @RequestBody CreateAuthorRequest request) {
    return ResponseEntity.status(HttpStatus.CREATED).body(authorService.create(request));
  }

  // Demonstrates the @OneToMany side of the relationship: the nested "books" array is
  // populated from Author.books.
  @GetMapping("/{id}")
  public AuthorResponse find(@PathVariable long id) {
    return authorService.find(id);
  }
}
