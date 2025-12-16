package com.epam.librarycatalog.repository;


import com.epam.librarycatalog.model.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    Page<Book> findByTitleContainingIgnoreCase(String title, Pageable pageable);
    Page<Book> findByAuthorNameContainingIgnoreCase(String author, Pageable pageable);
    Page<Book> findByCategoryNameContainingIgnoreCase(String category, Pageable pageable);

}