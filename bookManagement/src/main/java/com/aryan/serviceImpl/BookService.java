package com.aryan.serviceImpl;

import com.aryan.entity.Book;

import java.util.List;

public interface BookService {



    List<Book> createBooks(List<Book>  book);


    List<Book> getAllBook();

    Book getBookByid(long id);

    Book updateBookByid(long id, Book book);

    Book createBook(Book book);

    void deleteByid(long id);

    List<Book> getBookByName(String bookName);

    List<Book> getBookByAuthor(String bookAuthor);
}
