package com.example.webtech;

import com.example.webtech.model.Book;
import com.example.webtech.model.BookRepository;
import com.example.webtech.web.BookController;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class BookControllerTest {

    @Autowired
    private BookController controller;

    @Autowired
    private BookRepository repo;

    @BeforeEach
    void clean() {
        repo.deleteAll();
    }

    @Test
    void testGetAllBooks_initiallyEmpty() {
        assertTrue(controller.getAllBooks().isEmpty());
    }

    @Test
    void testCreateBook_returnsBookWithId() {
        Book saved = controller.createBook(new Book(null, "1984", "Orwell", "reading", 5));
        assertNotNull(saved.getId());
        assertEquals("1984", saved.getTitle());
    }

    @Test
    void testCreateBook_persistsInDatabase() {
        controller.createBook(new Book(null, "Brave New World", "Huxley", "finished", 4));
        assertEquals(1, controller.getAllBooks().size());
    }

    @Test
    void testCreateMultipleBooks() {
        controller.createBook(new Book(null, "Book A", "Author A", "reading", 4));
        controller.createBook(new Book(null, "Book B", "Author B", "finished", 5));
        assertEquals(2, controller.getAllBooks().size());
    }

    @Test
    void testGetBookById_returnsCorrectBook() {
        Book saved = controller.createBook(new Book(null, "Dune", "Herbert", "want-to-read", 5));
        ResponseEntity<Book> response = controller.getBookById(saved.getId());
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Dune", response.getBody().getTitle());
    }

    @Test
    void testGetBookById_returns404WhenNotFound() {
        ResponseEntity<Book> response = controller.getBookById(9999L);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    void testRepositoryFindAll() {
        repo.save(new Book(null, "Book 1", "Author 1", "reading", 3));
        repo.save(new Book(null, "Book 2", "Author 2", "finished", 4));
        assertEquals(2, repo.findAll().size());
    }

    @Test
    void testRepositoryFindByIdExists() {
        Book saved = repo.save(new Book(null, "Test", "Tester", "reading", 5));
        var found = repo.findById(saved.getId());
        assertTrue(found.isPresent());
        assertEquals("Test", found.get().getTitle());
    }

    @Test
    void testRepositoryFindByIdNotExists() {
        assertFalse(repo.findById(9999L).isPresent());
    }

    @Test
    void testCreateBook_preservesAllFields() {
        Book saved = controller.createBook(new Book(null, "Sapiens", "Harari", "finished", 5));
        assertEquals("Sapiens", saved.getTitle());
        assertEquals("Harari", saved.getAuthor());
        assertEquals("finished", saved.getStatus());
        assertEquals(5, saved.getRating());
    }
}
