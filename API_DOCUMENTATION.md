# Library Book Inventory System — API Documentation

## 1. Base URL

**Local:**
`http://localhost:8085/api/books`

**Production:**
`https://librarybookinventory-week5-springboot.onrender.com/api/books`

## 2. API Endpoints

### 2.1 Get All Books

- Method: GET
- Endpoint: `/api/books`
- Description: Retrieves all books from the database.

**Example response:**

```json
[
  {
    "isbn": "JAVA101",
    "title": "Java Programming",
    "author": "James Gosling",
    "publicationYear": 2020
  }
]
```

### 2.2 Add a New Book

- Method: POST
- Endpoint: `/api/books`
- Description: Adds a new book to the database.

**Request body:**

```json
{
  "isbn": "SPRING101",
  "title": "Spring Boot Basics",
  "author": "Craig Walls",
  "publicationYear": 2024
}
```

**Successful response:** `201 Created`

### 2.3 Get Book by ISBN

- Method: GET
- Endpoint: `/api/books/{isbn}`
- Description: Retrieves a particular book using its ISBN.

**Example:**

`GET /api/books/JAVA101`

**Example response:**

```json
{
  "isbn": "JAVA101",
  "title": "Java Programming",
  "author": "James Gosling",
  "publicationYear": 2020
}
```

### 2.4 Update a Book

- Method: PUT
- Endpoint: `/api/books/{isbn}`
- Description: Updates an existing book.

**Request body:**

```json
{
  "isbn": "SPRING101",
  "title": "Spring Boot Masterclass",
  "author": "Craig Walls",
  "publicationYear": 2025
}
```

**Successful response:** `200 OK`

### 2.5 Delete a Book

- Method: DELETE
- Endpoint: `/api/books/{isbn}`
- Description: Deletes a book using its ISBN.

**Example:**

`DELETE /api/books/SPRING101`

**Successful response:** `200 OK`

```text
Book deleted successfully with ISBN: SPRING101
```

### 2.6 Search Books by Title

- Method: GET
- Endpoint: `/api/books/search/title?title=Java`
- Description: Searches for books using their title.

### 2.7 Search Books by Author

- Method: GET
- Endpoint: `/api/books/search/author?author=James`
- Description: Searches for books using their author's name.

### 2.8 Count Total Books

- Method: GET
- Endpoint: `/api/books/count`
- Description: Returns the total number of books.

**Example response:**

```json
1
```

## 3. Testing Summary

The following eight API operations were successfully tested using Postman and the deployed application:

| Operation | Result |
|---|---|
| GET All Books | Passed |
| GET Book by ISBN | Passed |
| Search by Title | Passed |
| Search by Author | Passed |
| Count Books | Passed |
| POST Book | Passed |
| PUT Book | Passed |
| DELETE Book | Passed |

## 4. Tools Used

- Postman — API testing
- Spring Boot — REST API development
- PostgreSQL — Database
- Neon — Cloud database hosting
- Render — Application deployment