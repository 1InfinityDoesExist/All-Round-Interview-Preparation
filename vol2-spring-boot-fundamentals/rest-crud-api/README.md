# REST CRUD API

The flagship module: one cohesive, realistic layered REST API combining book Topics 11-18
(REST APIs, Controllers, Services, the Repository layer, JPA & Hibernate, Entity Relationships,
Validation, and Exception Handling) into a working `Book`/`Author` domain, structured exactly
the way `jpa-order-items` demonstrates its own relationship: `Controller -> Service ->
Repository -> Database`, one direction only.

- **Entities & relationship**: `Author` `@OneToMany` `Book` / `Book` `@ManyToOne` `Author`
  (explicitly `fetch = FetchType.LAZY` on the `@ManyToOne` side, overriding JPA's dangerous
  EAGER default for that annotation). `Author.addBook()` keeps both sides of the bidirectional
  relationship in sync, and `cascade = ALL, orphanRemoval = true` means deleting an author
  cascades to their books.
- **Full CRUD** on the primary resource: `GET /books`, `GET /books/{id}`, `POST /books`,
  `PUT /books/{id}` (full replace), `DELETE /books/{id}`. `Author` gets the supporting
  `POST /authors` and `GET /authors/{id}` (the latter returns the author's books, showing the
  `@OneToMany` side in the response).
- **Validation**: `CreateAuthorRequest`/`CreateBookRequest` use `@NotBlank`, `@Size`, `@Email`,
  `@NotNull`, `@Min`/`@Max`. `@Valid` on the controller parameters means a malformed request
  never reaches the service layer.
- **Exception handling**: `ApiExceptionHandler` (`@RestControllerAdvice`) returns a structured
  JSON body for both validation failures (`400`, with a `fieldErrors` map) and not-found cases
  (`404`, one handler per entity type), plus a catch-all `500` handler that never leaks
  `ex.getMessage()` for unanticipated exceptions.

H2 in-memory database, schema recreated on every restart (`ddl-auto=create-drop`) -- fine for
a demo, never for production (see Topic 15's notes on why `ddl-auto` should be `validate`/`none`
plus real migrations in a real environment).

Run:

```bash
mvn spring-boot:run
```
