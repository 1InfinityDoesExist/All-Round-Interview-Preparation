package com.codivora.education.restcrudapi.dto;

import com.codivora.education.restcrudapi.entity.Book;

public record BookResponse(
    long id, String title, String isbn, int publishedYear, long authorId, String authorName) {
  public static BookResponse from(Book book) {
    return new BookResponse(
        book.getId(),
        book.getTitle(),
        book.getIsbn(),
        book.getPublishedYear(),
        book.getAuthor().getId(),
        book.getAuthor().getName());
  }
}
