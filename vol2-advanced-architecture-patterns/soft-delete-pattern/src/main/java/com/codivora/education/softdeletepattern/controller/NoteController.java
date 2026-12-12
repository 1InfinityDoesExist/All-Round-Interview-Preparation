package com.codivora.education.softdeletepattern.controller;

import com.codivora.education.softdeletepattern.dto.CreateNoteRequest;
import com.codivora.education.softdeletepattern.dto.NoteResponse;
import com.codivora.education.softdeletepattern.entity.Note;
import com.codivora.education.softdeletepattern.service.NoteService;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NoteController {

  private final NoteService noteService;

  public NoteController(NoteService noteService) {
    this.noteService = noteService;
  }

  @PostMapping("/notes")
  public ResponseEntity<NoteResponse> create(@RequestBody CreateNoteRequest request) {
    Note note = noteService.create(request.content());
    return ResponseEntity.status(HttpStatus.CREATED).body(NoteResponse.from(note));
  }

  /** Default list: only non-deleted notes, exactly like an ordinary application screen. */
  @GetMapping("/notes")
  public List<NoteResponse> listActive() {
    return noteService.listActive().stream().map(NoteResponse::from).toList();
  }

  /**
   * Admin-only view of the "recycle bin": notes that are soft-deleted but still physically present
   * in the table.
   */
  @GetMapping("/notes/deleted")
  public List<NoteResponse> listDeleted() {
    return noteService.listDeleted().stream().map(NoteResponse::from).toList();
  }

  /**
   * {@code includeDeleted=true} deliberately bypasses the "hide deleted" rule so an admin can look
   * up one specific note regardless of its deleted state; otherwise this behaves like a normal
   * single-resource lookup and 404s on a deleted note.
   */
  @GetMapping("/notes/{id}")
  public NoteResponse getOne(
      @PathVariable Long id, @RequestParam(defaultValue = "false") boolean includeDeleted) {
    Note note = includeDeleted ? noteService.get(id) : noteService.getVisible(id);
    return NoteResponse.from(note);
  }

  /** Soft delete: flips is_deleted + stamps deleted_at. The row is never removed. */
  @DeleteMapping("/notes/{id}")
  public ResponseEntity<Void> softDelete(@PathVariable Long id) {
    noteService.softDelete(id);
    return ResponseEntity.noContent().build();
  }

  @PostMapping("/notes/{id}/restore")
  public NoteResponse restore(@PathVariable Long id) {
    return NoteResponse.from(noteService.restore(id));
  }
}
