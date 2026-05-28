package com.library_management.backend.practice.project.service;


import com.library_management.backend.practice.project.entity.Book;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


public interface BookService {

    List<Book> findAllBooks();

    Book findBookById(Long id);

    List<Book> findAllByBookName(String bookName);

    List<Book> findAllBooksByAuthor(String author);

    List<Book> findAllBooksByAuthorAndBookName(String author, String bookName);

    Book createBook(Book book);

    Book updateBook(Book book);

    void deleteBookById(Long id);

    Book findBookByName(String bookName);

}