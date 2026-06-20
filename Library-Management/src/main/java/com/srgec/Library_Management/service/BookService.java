package com.srgec.Library_Management.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.srgec.Library_Management.model.Book;
import com.srgec.Library_Management.repository.BookRepository;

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
        return bookRepository.save(book);
    }

    // DELETE book
    public void deleteBook(Integer id) {
        bookRepository.deleteById(id);
    }

    // GET book by id
    public Book getBookById(Integer id) {
        return bookRepository.findById(id).orElse(null);
    }
    public Book updateBook(Integer id, Book newBook) {

    Book existingBook = bookRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));

    existingBook.setTitle(newBook.getTitle());
    existingBook.setAuthor(newBook.getAuthor());
    existingBook.setSubject(newBook.getSubject());
    existingBook.setQuantity(newBook.getQuantity());

    return bookRepository.save(existingBook);
}
}