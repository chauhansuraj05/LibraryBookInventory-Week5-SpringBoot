
package com.library.inventory.service;

import com.library.inventory.entity.Book;
import com.library.inventory.repository.BookRepository;
import com.library.inventory.exception.BookNotFoundException;
import com.library.inventory.exception.DuplicateBookException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookService bookService;

    // Test adding a book
    @Test
    void testAddBook() {

        Book book = new Book(
                "TEST101",
                "Java Programming",
                "James Gosling",
                2024
        );

        when(bookRepository.existsById("TEST101"))
                .thenReturn(false);

        when(bookRepository.save(book))
                .thenReturn(book);

        Book result = bookService.addBook(book);

        assertNotNull(result);
        assertEquals("TEST101", result.getIsbn());

        verify(bookRepository).save(book);
    }

    // Test duplicate ISBN
    @Test
    void testAddDuplicateBook() {

        Book book = new Book(
                "TEST101",
                "Java Programming",
                "James Gosling",
                2024
        );

        when(bookRepository.existsById("TEST101"))
                .thenReturn(true);

        assertThrows(
                DuplicateBookException.class,
                () -> bookService.addBook(book)
        );

        verify(bookRepository, never()).save(any(Book.class));
    }

    // Test getting all books
    @Test
    void testGetAllBooks() {

        List<Book> books = List.of(
                new Book("TEST101", "Java", "James", 2024),
                new Book("TEST102", "Spring Boot", "John", 2025)
        );

        when(bookRepository.findAll()).thenReturn(books);

        List<Book> result = bookService.getAllBooks();

        assertEquals(2, result.size());
        verify(bookRepository).findAll();
    }

    // Test getting a book by ISBN
    @Test
    void testGetBookByIsbn() {

        Book book = new Book(
                "TEST101", "Java", "James", 2024
        );

        when(bookRepository.findById("TEST101"))
                .thenReturn(Optional.of(book));

        Book result = bookService.getBookByIsbn("TEST101");

        assertNotNull(result);
        assertEquals("TEST101", result.getIsbn());
    }

    // Test book not found
    @Test
    void testGetBookByIsbnNotFound() {

        when(bookRepository.findById("UNKNOWN"))
                .thenReturn(Optional.empty());

        assertThrows(
                BookNotFoundException.class,
                () -> bookService.getBookByIsbn("UNKNOWN")
        );
    }

    // Test updating a book
    @Test
    void testUpdateBook() {

        Book existingBook = new Book(
                "TEST101", "Java", "James", 2024
        );

        Book updatedBook = new Book(
                "TEST101", "Advanced Java", "James Gosling", 2025
        );

        when(bookRepository.findById("TEST101"))
                .thenReturn(Optional.of(existingBook));

        when(bookRepository.save(any(Book.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Book result = bookService.updateBook("TEST101", updatedBook);

        assertEquals("Advanced Java", result.getTitle());
        assertEquals("James Gosling", result.getAuthor());
        assertEquals(2025, result.getPublicationYear());
    }

    // Test deleting a book
    @Test
    void testDeleteBook() {

        Book book = new Book(
                "TEST101", "Java", "James", 2024
        );

        when(bookRepository.findById("TEST101"))
                .thenReturn(Optional.of(book));

        bookService.deleteBook("TEST101");

        verify(bookRepository).delete(book);
    }

    // Test searching books by title
    @Test
    void testSearchBooksByTitle() {

        List<Book> books = List.of(
                new Book("TEST101", "Java Programming", "James", 2024)
        );

        when(bookRepository.findByTitleContainingIgnoreCase("Java"))
                .thenReturn(books);

        List<Book> result = bookService.searchBooksByTitle("Java");

        assertEquals(1, result.size());
        assertEquals("Java Programming", result.get(0).getTitle());
    }

    // Test searching books by author
    @Test
    void testSearchBooksByAuthor() {

        List<Book> books = List.of(
                new Book("TEST101", "Java", "James Gosling", 2024)
        );

        when(bookRepository.findByAuthorContainingIgnoreCase("James"))
                .thenReturn(books);

        List<Book> result = bookService.searchBooksByAuthor("James");

        assertEquals(1, result.size());
    }

    // Test total book count
    @Test
    void testGetTotalBooks() {

        when(bookRepository.count()).thenReturn(5L);

        long result = bookService.getTotalBooks();

        assertEquals(5L, result);
    }
}
