#!/usr/bin/env bash

echo "Create an author:"
curl --request POST http://localhost:9934/authors \
  --header 'Content-Type: application/json' \
  --data '{"name":"Martin Fowler","email":"martin@example.com"}'
echo

echo "Create a book for that author (authorId=1):"
curl --request POST http://localhost:9934/books \
  --header 'Content-Type: application/json' \
  --data '{"title":"Refactoring","isbn":"9780134757599","publishedYear":2018,"authorId":1}'
echo

echo "List all books:"
curl http://localhost:9934/books
echo

echo "Get one book:"
curl http://localhost:9934/books/1
echo

echo "Get the author (shows the @OneToMany books list):"
curl http://localhost:9934/authors/1
echo

echo "Replace (PUT) the book -- full resource replace:"
curl --request PUT http://localhost:9934/books/1 \
  --header 'Content-Type: application/json' \
  --data '{"title":"Refactoring, 2nd Edition","isbn":"9780134757599","publishedYear":2019,"authorId":1}'
echo

echo "Validation failure (blank title, missing authorId) -> 400 with field errors:"
curl --request POST http://localhost:9934/books \
  --header 'Content-Type: application/json' \
  --data '{"title":"","isbn":"123","publishedYear":1200}'
echo

echo "Not-found -> 404:"
curl http://localhost:9934/books/999
echo

echo "Delete the book -> 204:"
curl --request DELETE --include http://localhost:9934/books/1
echo
