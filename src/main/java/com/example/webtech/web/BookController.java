package com.example.webtech.web;

import com.example.webtech.model.Book;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class BookController {

    private final List<Book> books = List.of(
            new Book(1L, "The Power of now", "Eckhart", "READ", 5),
            new Book(2L, "Women at point zero", "Nawal El Saadawi", "READING", 4),
            new Book(3L, "when the body says no", "Gabor Mate", "WANT_TO_READ", null),
            new Book(4L, "how to change your mind", "Michael Pollan", "READ", 4)
    );

    @GetMapping("/books")
    public ResponseEntity<List<Book>> getAllBooks() {
        return ResponseEntity.ok(books);
    }

    @GetMapping("/books/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id) {
        return books.stream()
                .filter(b -> b.getId().equals(id))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}