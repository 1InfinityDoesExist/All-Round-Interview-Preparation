package com.codivora.education.softdeletepattern.service;

import com.codivora.education.softdeletepattern.entity.Note;
import com.codivora.education.softdeletepattern.exception.NoteNotFoundException;
import com.codivora.education.softdeletepattern.repository.NoteRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class NoteService {

  private final NoteRepository noteRepository;

  public NoteService(NoteRepository noteRepository) {
    this.noteRepository = noteRepository;
  }

  @Transactional
  public Note create(String content) {
    return noteRepository.save(new Note(content));
  }

  /**
   * The default, everyday read path: only non-deleted notes, exactly like every other ordinary
   * query in a real application would see.
   */
  public List<Note> listActive() {
    return noteRepository.findByIsDeletedFalseOrderByIdAsc();
  }

  /**
   * The admin-only equivalent of "empty the trash view" — deliberately reaches past the normal
   * filter to show what's still physically there but hidden.
   */
  public List<Note> listDeleted() {
    return noteRepository.findByIsDeletedTrueOrderByIdAsc();
  }

  /**
   * Plain lookup by id with no filtering at all — used by the admin {@code includeDeleted=true}
   * view, since a soft-deleted row is still a real row.
   */
  public Note get(Long id) {
    return noteRepository.findById(id).orElseThrow(() -> new NoteNotFoundException(id));
  }

  /**
   * Same lookup, but honors the normal "deleted notes don't exist" rule for callers that didn't
   * explicitly ask to see deleted rows.
   */
  public Note getVisible(Long id) {
    Note note = get(id);
    if (note.isDeleted()) {
      throw new NoteNotFoundException(id);
    }
    return note;
  }

  @Transactional
  public void softDelete(Long id) {
    Note note = get(id);
    note.softDelete(); // UPDATE is_deleted=true, deleted_at=now() -- never a real DELETE
  }

  @Transactional
  public Note restore(Long id) {
    Note note = get(id);
    note.restore(); // is_deleted=false, deleted_at=null -- instant, zero data loss
    return note;
  }
}
