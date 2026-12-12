package com.codivora.education.softdeletepattern.exception;

public class NoteNotFoundException extends RuntimeException {

  public NoteNotFoundException(Long id) {
    super("note " + id + " was not found");
  }
}
