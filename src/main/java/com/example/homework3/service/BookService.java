
package com.example.homework3.service;

import com.example.homework3.model.Book;

import java.util.List;

public interface BookService {

    List<Book> getAllBooks();

    Book addBook(Book book);

    void deleteBook(Long id);
}
