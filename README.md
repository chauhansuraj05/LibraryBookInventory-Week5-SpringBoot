# Library Book Inventory System

A RESTful Library Book Inventory Management System built using Java, Spring Boot, Spring Data JPA, and PostgreSQL. The application allows users to manage library books through REST APIs.

## Live Application

**Live API:** https://librarybookinventory-week5-springboot.onrender.com

**GitHub Repository:** https://github.com/chauhansuraj05/LibraryBookInventory-Week5-SpringBoot

## Technologies Used

- Java 21
- Spring Boot 4
- Spring Data JPA
- Hibernate
- PostgreSQL
- Maven
- Docker
- Git and GitHub
- Render
- Neon PostgreSQL
- Postman

## Features

- Add a new book
- Retrieve all books
- Retrieve a book using ISBN
- Update book information
- Delete a book
- Search books by title
- Search books by author
- Count total books
- Global exception handling
- PostgreSQL database integration

## Project Structure

```text
src/main/java/com/library/inventory/
├── controller/
├── entity/
├── exception/
├── repository/
├── service/
└── LibraryBookInventoryApplication.java

src/main/resources/
└── application.properties
```

## API Endpoints

Base URL:

```text
https://librarybookinventory-week5-springboot.onrender.com/api/books
```

| Method | Endpoint | Description |
|---|---|---|
| GET | /api/books | Get all books |
| POST | /api/books | Add a new book |
| GET | /api/books/{isbn} | Get book by ISBN |
| PUT | /api/books/{isbn} | Update a book |
| DELETE | /api/books/{isbn} | Delete a book |
| GET | /api/books/search/title?title=Java | Search by title |
| GET | /api/books/search/author?author=James | Search by author |
| GET | /api/books/count | Count books |

## Sample Book JSON

```json
{
  "isbn": "JAVA101",
  "title": "Java Programming",
  "author": "James Gosling",
  "publicationYear": 2020
}
```

## Local Installation and Setup

1. Clone the repository:

```bash
git clone https://github.com/chauhansuraj05/LibraryBookInventory-Week5-SpringBoot.git
```

2. Open the project in IntelliJ IDEA.

3. Configure your PostgreSQL database.

4. Set the following environment variables:

```text
SPRING_DATASOURCE_URL
SPRING_DATASOURCE_USERNAME
SPRING_DATASOURCE_PASSWORD
```

5. Build the application:

```bash
mvn clean package
```

6. Run the application:

```bash
mvn spring-boot:run
```

The application runs locally on port 8085 by default.

## Deployment

The application is deployed using:

- GitHub for source code management
- Docker for containerization
- Render for application hosting
- Neon PostgreSQL for cloud database hosting

## API Testing

All eight API operations were tested successfully using Postman and the live deployment.

## API Testing with Postman

The REST APIs can be tested using Postman.

### Live API Base URL

```text
https://librarybookinventory-week5-springboot.onrender.com/api/books
```

### Available API Requests

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/api/books` | Retrieve all books |
| GET | `/api/books/JAVA101` | Retrieve a book by ISBN |
| GET | `/api/books/search/title?title=Java` | Search books by title |
| GET | `/api/books/search/author?author=James` | Search books by author |
| GET | `/api/books/count` | Count total books |
| POST | `/api/books` | Add a new book |
| PUT | `/api/books/SPRING101` | Update a book |
| DELETE | `/api/books/SPRING101` | Delete a book |

### Example POST Request

**Method:** POST

**URL:**
```text
https://librarybookinventory-week5-springboot.onrender.com/api/books
```

**Body → raw → JSON**

```json
{
  "isbn": "SPRING101",
  "title": "Spring Boot Basics",
  "author": "Craig Walls",
  "publicationYear": 2024
}
```

### Example PUT Request

**Method:** PUT

**URL:**
```text
https://librarybookinventory-week5-springboot.onrender.com/api/books/SPRING101
```

**Body → raw → JSON**

```json
{
  "isbn": "SPRING101",
  "title": "Spring Boot Masterclass",
  "author": "Craig Walls",
  "publicationYear": 2025
}
```

### Example DELETE Request

**Method:** DELETE

**URL:**
```text
https://librarybookinventory-week5-springboot.onrender.com/api/books/SPRING101
```

No request body is required.

### Testing Results

All 8 API operations were successfully tested using Postman against the deployed application.
## Author

**Suraj Chauhan**

GitHub: https://github.com/chauhansuraj05