
package com.example.homework3.service;

import com.example.homework3.exception.BookNotFoundException;
import com.example.homework3.model.Book;
import com.example.homework3.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Book addBook(Book book) {

        if (book.getTitle() == null || book.getTitle().isBlank()) {
            throw new IllegalArgumentException("Book title cannot be empty");
        }

        if (book.getAuthor() == null || book.getAuthor().isBlank()) {
            throw new IllegalArgumentException("Book author cannot be empty");
        }

        return bookRepository.save(book);
    }

    public void deleteBook(Long id) {

        boolean deleted = bookRepository.deleteById(id);

        if (!deleted) {
            throw new BookNotFoundException(
                    "Book with ID " + id + " was not found"
            );
        }
    }
}
