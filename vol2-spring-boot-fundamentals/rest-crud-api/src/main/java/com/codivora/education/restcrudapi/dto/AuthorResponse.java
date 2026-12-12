package com.codivora.education.restcrudapi.dto;

import com.codivora.education.restcrudapi.entity.Author;
import java.util.List;

public record AuthorResponse(long id, String name, String email, List<BookSummary> books) {
  public static AuthorResponse from(Author author) {
    return new AuthorResponse(
        author.getId(),
        author.getName(),
        author.getEmail(),
        author.getBooks().stream().map(b -> new BookSummary(b.getId(), b.getTitle())).toList());
  }
}
