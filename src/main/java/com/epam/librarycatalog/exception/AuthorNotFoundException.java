package com.epam.librarycatalog.exception;

public class AuthorNotFoundException extends RuntimeException {
    public AuthorNotFoundException(Long id) {
        super("Cannot find author with id=" + id);
    }
}