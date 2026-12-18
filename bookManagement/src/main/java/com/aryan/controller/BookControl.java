package com.aryan.controller;


import com.aryan.entity.Book;
import com.aryan.serviceImpl.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/book")
public class BookControl{

    @Autowired
    private BookService bookService;

    @PostMapping("/createBooks")
    public List<Book> createBooks(@RequestBody List<Book> book){
        return bookService.createBooks(book);
    }
    @GetMapping("/getAllBook")
    public List<Book> getAllBook(){
        return bookService.getAllBook();
    }
    @GetMapping("/getByid/{id}")
    public Book getBookByid(@PathVariable long id) {
        return (Book) bookService.getBookByid(id);
    }
    @PutMapping("/updateByid/{id}")
    public Book updateBookByid(@PathVariable long id,@RequestBody  Book book){
        return (Book) bookService.updateBookByid(id, book);
    }
    @PostMapping("/createBook")
    public Book createBook(@RequestBody Book book){
        return bookService.createBook(book);
    }
    @DeleteMapping("/deleteByid/{id}")
    public void deleteByid(@PathVariable long id) {bookService.deleteByid(id);
    }
    @GetMapping("/getByName/{bookName}")
    public List<Book> getByBookName(@PathVariable String bookName){
        return (List<Book>) bookService.getBookByName(bookName);
    }
    @GetMapping("/getByAuthor/{bookAuthor}")
    public List<Book> getBookByAuthor(@PathVariable String bookAuthor){
        return(List<Book>) bookService.getBookByAuthor(bookAuthor);
    }
}