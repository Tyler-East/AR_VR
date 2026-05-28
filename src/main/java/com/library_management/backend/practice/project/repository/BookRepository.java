package com.library_management.backend.practice.project.repository;


import com.library_management.backend.practice.project.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    List<Book> findBooksByBookName(String bookName);

   List<Book> findBookByBookAuthor(String bookAuthor);

   Book findBookByBookName(String bookName);

   List<Book> findBookByBookAuthorAndBookName(String bookAuthor, String bookName);
}
