package com.codivora.education.softdeletepattern.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;

// "NOTE" isn't reserved in standard SQL, but several database dialects DO reserve it as
// a synonym-ish/annotation keyword, so — matching this repo's convention of never
// trusting a bare entity name to be a safe table name — the table is named explicitly.
@Entity
@Table(name = "notes")
public class Note {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String content;

  private boolean isDeleted = false;

  private Instant deletedAt;

  protected Note() {
    // JPA
  }

  public Note(String content) {
    this.content = content;
  }

  public Long getId() {
    return id;
  }

  public String getContent() {
    return content;
  }

  public boolean isDeleted() {
    return isDeleted;
  }

  public Instant getDeletedAt() {
    return deletedAt;
  }

  /** Logical delete: flag it and stamp when, never actually remove the row. */
  public void softDelete() {
    this.isDeleted = true;
    this.deletedAt = Instant.now();
  }

  /** Undo a soft delete with zero data loss, since nothing was ever removed. */
  public void restore() {
    this.isDeleted = false;
    this.deletedAt = null;
  }
}
