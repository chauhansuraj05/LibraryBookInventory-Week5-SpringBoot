
package com.library.inventory.exception;

public class BookNotFoundException extends RuntimeException {

    public BookNotFoundException(String message) {

        super(message);
    }
}
