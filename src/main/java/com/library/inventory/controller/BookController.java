
package com.library.inventory.controller;

import com.library.inventory.entity.Book;
import com.library.inventory.service.BookService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    // 1. Add Book
    @PostMapping
    public ResponseEntity<Book> addBook(@Valid @RequestBody Book book) {
        Book savedBook = bookService.addBook(book);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(savedBook);
    }

    // 2. Get All Books
    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks() {
        List<Book> books = bookService.getAllBooks();

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(books);
    }

    // 3. Get Book by ISBN
    @GetMapping("/{isbn}")
    public ResponseEntity<Book> getBookByIsbn(@PathVariable String isbn) {
        Book book = bookService.getBookByIsbn(isbn);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(book);
    }

    // 4. Update Book
    @PutMapping("/{isbn}")
    public ResponseEntity<Book> updateBook(
            @PathVariable String isbn,
            @Valid @RequestBody Book book) {

        Book updatedBook = bookService.updateBook(isbn, book);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(updatedBook);
    }

    // 5. Delete Book
    @DeleteMapping("/{isbn}")
    public ResponseEntity<String> deleteBook(@PathVariable String isbn) {
        bookService.deleteBook(isbn);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body("Book deleted successfully with ISBN: " + isbn);
    }

    // 6. Search Books by Title
    @GetMapping("/search/title")
    public ResponseEntity<List<Book>> searchBooksByTitle(
            @RequestParam String title) {

        List<Book> books = bookService.searchBooksByTitle(title);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(books);
    }

    // 7. Search Books by Author
    @GetMapping("/search/author")
    public ResponseEntity<List<Book>> searchBooksByAuthor(
            @RequestParam String author) {

        List<Book> books = bookService.searchBooksByAuthor(author);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(books);
    }

    // 8. Count Total Books
    @GetMapping("/count")
    public ResponseEntity<Long> getTotalBooks() {
        long totalBooks = bookService.getTotalBooks();

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(totalBooks);
    }
}
