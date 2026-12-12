package com.codivora.education.restcrudapi.service;

import com.codivora.education.restcrudapi.dto.BookResponse;
import com.codivora.education.restcrudapi.dto.CreateBookRequest;
import com.codivora.education.restcrudapi.entity.Author;
import com.codivora.education.restcrudapi.entity.Book;
import com.codivora.education.restcrudapi.exception.BookNotFoundException;
import com.codivora.education.restcrudapi.repository.BookRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BookService {
  private final BookRepository bookRepository;
  private final AuthorService authorService;

  public BookService(BookRepository bookRepository, AuthorService authorService) {
    this.bookRepository = bookRepository;
    this.authorService = authorService;
  }

  @Transactional(readOnly = true)
  public List<BookResponse> findAll() {
    return bookRepository.findAll().stream().map(BookResponse::from).toList();
  }

  @Transactional(readOnly = true)
  public BookResponse find(long id) {
    return BookResponse.from(findEntity(id));
  }

  @Transactional
  public BookResponse create(CreateBookRequest request) {
    Author author = authorService.findEntity(request.authorId());
    Book book = new Book(request.title(), request.isbn(), request.publishedYear());
    author.addBook(book);
    return BookResponse.from(bookRepository.save(book));
  }

  // PUT semantics: replace the whole resource, including re-pointing the author if authorId
  // changed (book Topic 11's "PUT replaces entirely" rule).
  @Transactional
  public BookResponse replace(long id, CreateBookRequest request) {
    Book book = findEntity(id);
    book.setTitle(request.title());
    book.setIsbn(request.isbn());
    book.setPublishedYear(request.publishedYear());
    if (!book.getAuthor().getId().equals(request.authorId())) {
      Author newAuthor = authorService.findEntity(request.authorId());
      newAuthor.addBook(book);
    }
    return BookResponse.from(book);
  }

  @Transactional
  public void delete(long id) {
    if (!bookRepository.existsById(id)) {
      throw new BookNotFoundException(id);
    }
    bookRepository.deleteById(id);
  }

  private Book findEntity(long id) {
    return bookRepository.findById(id).orElseThrow(() -> new BookNotFoundException(id));
  }
}
