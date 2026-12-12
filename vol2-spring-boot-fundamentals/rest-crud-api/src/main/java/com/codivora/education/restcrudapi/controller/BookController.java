package com.codivora.education.restcrudapi.controller;

import com.codivora.education.restcrudapi.dto.BookResponse;
import com.codivora.education.restcrudapi.dto.CreateBookRequest;
import com.codivora.education.restcrudapi.service.BookService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// Full layered CRUD for the flagship resource of this module: Controller -> Service ->
// Repository -> Database, matching the strict one-directional dependency flow from book
// Topic 13, with @Valid-triggered bean validation (Topic 17) and centralized exception
// handling (Topic 18) backing every endpoint.
@RestController
@RequestMapping("/books")
public class BookController {
  private final BookService bookService;

  public BookController(BookService bookService) {
    this.bookService = bookService;
  }

  @GetMapping
  public List<BookResponse> listAll() {
    return bookService.findAll();
  }

  @GetMapping("/{id}")
  public BookResponse find(@PathVariable long id) {
    return bookService.find(id);
  }

  @PostMapping
  public ResponseEntity<BookResponse> create(@Valid @RequestBody CreateBookRequest request) {
    return ResponseEntity.status(HttpStatus.CREATED).body(bookService.create(request));
  }

  @PutMapping("/{id}")
  public BookResponse replace(
      @PathVariable long id, @Valid @RequestBody CreateBookRequest request) {
    return bookService.replace(id, request);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable long id) {
    bookService.delete(id);
    return ResponseEntity.noContent().build();
  }
}
