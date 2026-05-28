package com.library_management.backend.practice.project.controller;

import com.library_management.backend.practice.project.entity.Book;
import com.library_management.backend.practice.project.service.BookService;
import com.library_management.backend.practice.project.service.impl.BookServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;


@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/v1/books")
public class BookController {


    @Autowired
    private BookService bookservice; /* Product code this line and following */

    BookController(BookServiceImpl bookserviceimpl) {this.bookservice = bookserviceimpl; }

    @GetMapping()
    public List<Book> findAllBooks() {return bookservice.findAllBooks(); }

    @GetMapping("/id/{id}")
    public Book findBookById(@PathVariable long id) {return bookservice.findBookById(id); }

    @PostMapping()
    public Book createBook(@RequestBody Book book) {

        return bookservice.createBook(book);
    }

    @PostMapping("/add_books")
    public ResponseEntity<Book> createBook(@RequestBody List<Book> books) {
       for (Book book : books){
           bookservice.createBook(book);
       }
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @PutMapping()
    public Book updateBook( @RequestBody Book book) {
        return bookservice.updateBook(book);
    }

    @DeleteMapping("/id/{id}")
    public ResponseEntity<String> deleteBookById(@PathVariable Long id) {
        bookservice.deleteBookById(id);
        return ResponseEntity.ok("Book is deleted ");}


    @GetMapping("/{name}")
    public Book getBookByName(@PathVariable String name){
        return bookservice.findBookByName(name);
    }






}


