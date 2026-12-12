package com.codivora.education.softdeletepattern.dto;

import com.codivora.education.softdeletepattern.entity.Note;
import java.time.Instant;

public record NoteResponse(Long id, String content, boolean isDeleted, Instant deletedAt) {

  public static NoteResponse from(Note note) {
    return new NoteResponse(note.getId(), note.getContent(), note.isDeleted(), note.getDeletedAt());
  }
}
