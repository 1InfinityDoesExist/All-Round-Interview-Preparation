# Soft Delete Pattern

`Note` has `isDeleted` (default `false`) and a nullable `deletedAt`. `DELETE /notes/{id}`
never issues a real `DELETE` — `NoteService.softDelete` sets `isDeleted=true` and
`deletedAt=Instant.now()` on the row and saves it. `GET /notes` (the default, everyday
read path) only ever returns notes where `isDeleted=false`, via
`NoteRepository.findByIsDeletedFalseOrderByIdAsc` — a soft-deleted note simply stops
appearing there, even though its row is still physically in the `notes` table.

Two admin-only escape hatches make that physical row visible again on purpose: `GET
/notes/deleted` lists everything currently soft-deleted, and `GET
/notes/{id}?includeDeleted=true` looks up one specific note regardless of its deleted
state (without that flag, the same endpoint 404s on a deleted note, exactly like a normal
single-resource lookup would for a row that "doesn't exist"). `POST /notes/{id}/restore`
flips `isDeleted` back to `false` and clears `deletedAt` — instant recovery, zero data
loss, because nothing was ever actually removed.

Run:

```bash
mvn spring-boot:run
```
