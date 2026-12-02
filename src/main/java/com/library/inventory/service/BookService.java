
package com.library.inventory.service;

import com.library.inventory.entity.Book;
import com.library.inventory.exception.BookNotFoundException;
import com.library.inventory.exception.DuplicateBookException;
import com.library.inventory.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }



    public Book addBook(Book book) {

        if (bookRepository.existsById(book.getIsbn())) {
            throw new DuplicateBookException(
                    "Book already exists with ISBN: " + book.getIsbn()
            );
        }

        return bookRepository.save(book);
    }



    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }


    public Book getBookByIsbn(String isbn) {
        return bookRepository.findById(isbn)
                .orElseThrow(() -> new BookNotFoundException(
                        "Book not found with ISBN: " + isbn
                ));
    }


    public Book updateBook(String isbn, Book updatedBook) {

        Book existingBook = getBookByIsbn(isbn);

        existingBook.setTitle(updatedBook.getTitle());
        existingBook.setAuthor(updatedBook.getAuthor());
        existingBook.setPublicationYear(updatedBook.getPublicationYear());

        return bookRepository.save(existingBook);
    }


    public void deleteBook(String isbn) {
        Book book = getBookByIsbn(isbn);
        bookRepository.delete(book);
    }


    public List<Book> searchBooksByTitle(String title) {
        return bookRepository.findByTitleContainingIgnoreCase(title);
    }


    public List<Book> searchBooksByAuthor(String author) {
        return bookRepository.findByAuthorContainingIgnoreCase(author);
    }



    public long getTotalBooks() {
        return bookRepository.count();
    }

}
