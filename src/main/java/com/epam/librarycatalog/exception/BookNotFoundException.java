package com.epam.librarycatalog.exception;

public class BookNotFoundException extends RuntimeException {
    public BookNotFoundException(Long id) {
        super("Cannot find book with id=" + id);
    }
}