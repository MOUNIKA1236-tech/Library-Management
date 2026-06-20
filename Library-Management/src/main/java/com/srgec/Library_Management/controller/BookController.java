package com.srgec.Library_Management.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.srgec.Library_Management.model.Book;
import com.srgec.Library_Management.service.BookService;
@CrossOrigin(origins = "http://localhost:5173")

@RestController
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    // GET all books
    @GetMapping
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    // GET book by id
    @GetMapping("/{id}")
    public Book getBookById(@PathVariable Integer id) {
        return bookService.getBookById(id);
    }

    // ADD book
    @PostMapping
    public Book addBook(@RequestBody Book book) {
        return bookService.addBook(book);
    }

    // DELETE book
    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable Integer id) {
        bookService.deleteBook(id);
        return "Book deleted successfully!";
    }
    @PutMapping("/{id}")
public Book updateBook(@PathVariable Integer id, @RequestBody Book book) {
    return bookService.updateBook(id, book);
}
}