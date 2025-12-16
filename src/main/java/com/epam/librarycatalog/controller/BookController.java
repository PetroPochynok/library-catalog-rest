package com.epam.librarycatalog.controller;

import com.epam.librarycatalog.model.Book;
import com.epam.librarycatalog.repository.BookRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/books")
public class BookController {

    private final BookRepository bookRepository;

    public BookController(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @GetMapping
    @Cacheable(value = "books", key = "#pageable.pageNumber + '-' + #pageable.pageSize")
    public ResponseEntity<Page<Book>> getAllBooks(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        Page<Book> books = bookRepository.findAll(pageable);
        return ResponseEntity.ok(books);
    }

    @GetMapping("/{id}")
    @Cacheable(value = "booksSearch", key = "#title + '-' + #author + '-' + #category + '-' + #pageable.pageNumber + '-' + #pageable.pageSize")
    public ResponseEntity<Book> getBookById(@PathVariable Long id) {
        return bookRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @CacheEvict(value = {"books", "booksSearch"}, allEntries = true)
    public ResponseEntity<Book> createBook(@RequestBody Book book) {
        Book savedBook = bookRepository.save(book);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedBook);
    }

    @PutMapping("/{id}")
    @CacheEvict(value = {"books", "booksSearch"}, allEntries = true)
    public ResponseEntity<Book> updateBook(@PathVariable Long id, @RequestBody Book book) {
        return bookRepository.findById(id)
                .map(existingBook -> {
                    existingBook.setTitle(book.getTitle());

                    if (book.getAuthor() != null) {
                        existingBook.setAuthor(book.getAuthor());
                    }

                    if (book.getCategory() != null) {
                        existingBook.setCategory(book.getCategory());
                    }

                    Book updated = bookRepository.save(existingBook);
                    return ResponseEntity.ok(updated);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @CacheEvict(value = {"books", "booksSearch"}, allEntries = true)
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        bookRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    @Cacheable(value = "booksSearch", key = "#title + '-' + #author + '-' + #category + '-' + #pageable.pageNumber + '-' + #pageable.pageSize")
    public ResponseEntity<Page<Book>> searchBooks(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String author,
            @RequestParam(required = false) String category,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy
    ) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        Page<Book> books;

        if (title != null) {
            books = bookRepository.findByTitleContainingIgnoreCase(title, pageable);
        } else if (author != null) {
            books = bookRepository.findByAuthorNameContainingIgnoreCase(author, pageable);
        } else if (category != null) {
            books = bookRepository.findByCategoryNameContainingIgnoreCase(category, pageable);
        } else {
            books = bookRepository.findAll(pageable);
        }

        return ResponseEntity.ok(books);
    }


}
