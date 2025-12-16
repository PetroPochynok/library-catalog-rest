package com.epam.librarycatalog.exception;

public class CategoryNotFoundException extends RuntimeException {
    public CategoryNotFoundException(Long id) {
        super("Cannot find category with id=" + id);
    }
}
