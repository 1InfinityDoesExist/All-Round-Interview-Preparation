package com.codivora.education.softdeletepattern.repository;

import com.codivora.education.softdeletepattern.entity.Note;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NoteRepository extends JpaRepository<Note, Long> {

  // The "every normal read filters is_deleted=false" rule from the pattern, made
  // explicit as its own query method rather than hidden behind a global ORM filter —
  // so it's obvious, reading this interface, exactly which queries are "safe" (default)
  // reads and which ones (see findByIsDeletedTrue, or plain findById in the service's
  // admin path) deliberately reach past the filter.
  List<Note> findByIsDeletedFalseOrderByIdAsc();

  List<Note> findByIsDeletedTrueOrderByIdAsc();
}
