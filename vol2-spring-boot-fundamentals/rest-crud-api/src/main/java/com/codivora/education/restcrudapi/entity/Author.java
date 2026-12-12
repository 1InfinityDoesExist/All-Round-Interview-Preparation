package com.codivora.education.restcrudapi.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "authors")
public class Author {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private String name;

  @Column(nullable = false, unique = true)
  private String email;

  // Inverse side of the relationship -- Book.author (via author_id) owns the foreign key.
  // cascade = ALL + orphanRemoval means deleting an Author deletes its Books, and removing a
  // Book from this list (rather than just clearing the reference) deletes that row too.
  @OneToMany(mappedBy = "author", cascade = CascadeType.ALL, orphanRemoval = true)
  private final List<Book> books = new ArrayList<>();

  protected Author() {
    // required by Hibernate for reflection-based instantiation
  }

  public Author(String name, String email) {
    this.name = name;
    this.email = email;
  }

  public void addBook(Book book) {
    books.add(book);
    book.assignAuthor(this);
  }

  public Long getId() {
    return id;
  }

  public String getName() {
    return name;
  }

  public String getEmail() {
    return email;
  }

  public List<Book> getBooks() {
    return List.copyOf(books);
  }
}
