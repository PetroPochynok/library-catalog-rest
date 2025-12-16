# Library Catalog REST API

## 1. Functional and Non-Functional Requirements

### Functional Requirements
- **Authors**
    - Create, Read, Update, Delete authors.
    - Search authors by name (paginated, not cached).
    - Paginate author listings (cached).
- **Books**
    - Create, Read, Update, Delete books.
    - Search books by title, author, or category (paginated, not cached).
    - Paginate book listings (cached).
- **Categories**
    - Create, Read, Update, Delete categories.
    - Search categories by name (paginated, not cached).
    - Paginate category listings (cached).

### Non-Functional Requirements
- **Performance:** Response times should be under 200ms for standard queries.
- **Scalability:** API supports pagination for large datasets.
- **Security:** JWT-based authentication for all non-GET endpoints.
- **Reliability:** Referential integrity maintained for related entities.
- **Caching:** Frequently requested data (list endpoints) is cached; dynamic search endpoints are not cached to ensure up-to-date results.

---

## 2. Model Description

### Author
| Field | Type | Description |
|-------|------|-------------|
| id | Long | Auto-generated unique ID |
| name | String | Author's name |
| bio | String | Author's biography |
| books | List<Book> | Books written by the author |

### Book
| Field | Type | Description |
|-------|------|-------------|
| id | Long | Auto-generated unique ID |
| title | String | Book title |
| publishedDate | LocalDate | Date of publication |
| availableCopies | Integer | Number of available copies |
| author | Author | Reference to the author |
| category | Category | Reference to the category |

### Category
| Field | Type | Description |
|-------|------|-------------|
| id | Long | Auto-generated unique ID |
| name | String | Category name |
| books | List<Book> | Books under this category |

---

## 3. API Operations

### Authors

- `GET /authors` — Retrieve all authors (paginated, cached)
- `GET /authors/{id}` — Retrieve a specific author (cached)
- `POST /authors` — Create a new author (requires JWT)
- `PUT /authors/{id}` — Update an existing author (requires JWT)
- `DELETE /authors/{id}` — Delete an author (cannot delete if books exist, requires JWT)
- `GET /authors/search?name=` — Search authors by name (paginated, not cached)

### Books

- `GET /books` — Retrieve all books (paginated, cached)
- `GET /books/{id}` — Retrieve a specific book (cached)
- `POST /books` — Create a new book (requires JWT)
- `PUT /books/{id}` — Update an existing book (requires JWT)
- `DELETE /books/{id}` — Delete a book (requires JWT)
- `GET /books/search?title=&author=&category=` — Search books (paginated, not cached)

### Categories

- `GET /categories` — Retrieve all categories (paginated, cached)
- `GET /categories/{id}` — Retrieve a specific category (cached)
- `POST /categories` — Create a new category (requires JWT)
- `PUT /categories/{id}` — Update an existing category (requires JWT)
- `DELETE /categories/{id}` — Delete a category (cannot delete if books exist, requires JWT)
- `GET /categories/search?name=` — Search categories by name (paginated, not cached)

---

## 4. Status Codes

| Status Code | Meaning |
|-------------|---------|
| 200 | Successful operation |
| 201 | Resource created successfully |
| 204 | Resource deleted successfully |
| 400 | Bad request (invalid input) |
| 401 | Unauthorized (JWT missing or invalid) |
| 403 | Forbidden (insufficient permissions) |
| 404 | Resource not found |
| 409 | Conflict (e.g., deletion prevented due to foreign key constraints) |
| 500 | Internal server error |

---

## 5. Richardson Maturity Model (Level 3)

- **Resources:** Authors, Books, Categories
- **HTTP verbs:** GET, POST, PUT, DELETE
- **Hypermedia (HATEOAS):** Each resource includes links to related operations.

Example HATEOAS for Author:
```json
{
  "id": 1,
  "name": "John Doe",
  "bio": "Author biography...",
  "links": [
    { "rel": "self", "href": "/authors/1" },
    { "rel": "books", "href": "/authors/1/books" },
    { "rel": "update", "href": "/authors/1" },
    { "rel": "delete", "href": "/authors/1" }
  ]
}
```

---

## 6. Authentication

- **Method:** JWT (JSON Web Token)
- **Structure:**
```json
{
  "sub": "username",
  "roles": ["ROLE_USER"],
  "exp": 1718131200
}
```
- **Usage:** Include `Authorization: Bearer <token>` header in every request for non-GET endpoints.
- **Errors:**
    - `401 Unauthorized` — token missing or invalid
    - `403 Forbidden` — insufficient permissions

---

## 7. Pagination

- All collection endpoints support `page` and `size` query parameters.
- Example: `GET /books?page=0&size=10`

Response includes:
```json
{
  "content": [...],
  "pageable": {...},
  "totalPages": 5,
  "totalElements": 50
}
```

---

## 8. Caching

- Frequently requested GET endpoints are cached using `@Cacheable`:
    - `/books`
    - `/authors`
    - `/categories`
- **Cache invalidation** occurs on `POST`, `PUT`, `DELETE` operations.
- **Not cached:** Search endpoints with parameters (dynamic results).
- **Reasoning:** Cached endpoints return the same content for repeated requests, search endpoints depend on dynamic query parameters.

---

## 9. Example Requests

**Paginated GET:** `GET /books?page=0&size=5`

Response:
```json
{
  "content": [
    {
      "id": 1,
      "title": "Book Title",
      "publishedDate": "2025-01-01",
      "availableCopies": 5,
      "author": { "id": 1, "name": "John Doe" },
      "category": { "id": 1, "name": "Fiction" },
      "links": [...]
    }
  ],
  "pageable": { "pageNumber": 0, "pageSize": 5 },
  "totalPages": 10,
  "totalElements": 50
}
```

**Search GET (uncached):** `GET /books/search?title=Book&page=0&size=5`

Response:
```json
{
  "content": [...],
  "pageable": {...},
  "totalPages": 2,
  "totalElements": 8
}
```

