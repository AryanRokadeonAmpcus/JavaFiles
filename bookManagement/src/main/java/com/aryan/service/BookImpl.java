package com.aryan.service;

import com.aryan.entity.Book;
import com.aryan.repository.BookRepository;
import com.aryan.serviceImpl.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Collections;
import java.util.List;

@Service
public class BookImpl implements BookService {
    @Autowired
    private BookRepository bookRepository;
    public List<Book> createBooks(List<Book> book) {
        return bookRepository.saveAll(book);
    }

    //    public List<Book> createBook(List<Book> book) {
    //        return bookRepository.saveAll(book);
    //    }

    public List<Book> getAllBook() {
        return bookRepository.findAll();
    }

    @Override
    public Book getBookByid(long id) {
        return bookRepository.findById(id).orElse(null);
    }
    @Override
    public Book updateBookByid(long id, Book book) {
        Book chapter = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));
        chapter.setBookName(book.getBookName());
        chapter.setBookPrice(book.getBookPrice());
        chapter.setBookAuthor(book.getBookAuthor());
        return bookRepository.save(chapter);
    }
    @Override
    public Book createBook(Book book){
        return bookRepository.save(book);
    }
    @Override
    //    public void deleteByid(long id){
    //        if(!bookRepository.existsById(id)){
    //            throw getBookByid(id);
    //        }
    //        bookRepository.deleteByid(id);
    //    }
    public void deleteByid(long id) {

        if (!bookRepository.existsById(id)) {
            throw new RuntimeException("Book not found with id: " + id);
        }
        bookRepository.deleteById(id);
    }
    public List<Book> getBookByName(String bookName){
        return bookRepository.findByBookName(bookName);
    }
    public List<Book> getBookByAuthor(String bookAuthor) {
        return bookRepository.findByBookAuthor(bookAuthor);
    }
}