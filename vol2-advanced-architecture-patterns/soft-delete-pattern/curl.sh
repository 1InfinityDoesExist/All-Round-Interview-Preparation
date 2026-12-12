#!/usr/bin/env bash

echo "--- create a note ---"
curl --request POST http://localhost:9984/notes \
  --header 'Content-Type: application/json' \
  --data '{"content":"Buy milk"}'
echo

echo "--- normal list: shows the note ---"
curl http://localhost:9984/notes
echo

echo "--- soft-delete note 1 (sets is_deleted=true, deleted_at=now(), does NOT remove the row) ---"
curl --request DELETE http://localhost:9984/notes/1 -w '\nHTTP %{http_code}\n'
echo

echo "--- normal list again: note 1 is gone ---"
curl http://localhost:9984/notes
echo

echo "--- but the row still exists: admin 'deleted' view shows it ---"
curl http://localhost:9984/notes/deleted
echo

echo "--- and the includeDeleted=true single lookup finds it directly ---"
curl "http://localhost:9984/notes/1?includeDeleted=true"
echo

echo "--- restore it ---"
curl --request POST http://localhost:9984/notes/1/restore
echo

echo "--- normal list once more: note 1 reappears ---"
curl http://localhost:9984/notes
echo
