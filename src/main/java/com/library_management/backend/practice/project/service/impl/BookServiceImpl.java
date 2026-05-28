package com.library_management.backend.practice.project.service.impl;

import com.library_management.backend.practice.project.entity.Book;
import com.library_management.backend.practice.project.repository.BookRepository;
import com.library_management.backend.practice.project.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class BookServiceImpl implements BookService {

    @Autowired
    private BookRepository book_repository;



    @Override
    public List<Book> findAllBooks() {
        return book_repository.findAll();
    }

    @Override
    public Book findBookById(Long id) {
        return book_repository.findById(id).orElse(null);
    }

    @Override
    public List<Book> findAllByBookName(String bookName) {
        return book_repository.findBooksByBookName(bookName);
    }

    @Override
    public List<Book> findAllBooksByAuthor(String author) {
        return book_repository.findBookByBookAuthor(author);

    }

    @Override
    public List<Book> findAllBooksByAuthorAndBookName(String author, String bookName) {
        return book_repository.findBookByBookAuthorAndBookName(author ,bookName);

    }

    @Override
    public Book createBook(Book book) {
        Book optionalBook = book_repository.findBookByBookName(book.getBookName());
        if(optionalBook == null){
            return book_repository.save(book);
        }else{
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Book already exists");
        }

    }

    @Override
    public Book updateBook(Book book) {
        Book Book1 = book_repository.findById(book.getId()).orElse(null);
        if(Book1!=null){
            Book1.setBookName(book.getBookName());
            Book1.setBookAuthor(book.getBookAuthor());
            Book1.setBookPublisher(book.getBookPublisher());
            Book1.setBookISBN(book.getBookISBN());
            Book1.setBookDescription(book.getBookDescription());
            Book1.setBookCategory(book.getBookCategory());
            Book1.setBookStatus(book.getBookStatus());
            return book_repository.save(Book1);
        }
        else {
            return book_repository.save(book);
        }
    }

    @Override
    public void deleteBookById(Long id) {
        book_repository.deleteById(id);
    }


    @Override
    public Book findBookByName(String bookName){
        return book_repository.findBookByBookName(bookName);
    }
}
