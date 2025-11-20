package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
public class BookController {

    @GetMapping("/api/books")
    public List<Map<String, String>> getBooks() {
        return List.of(
                Map.of("id", "1", "title", "Harry Potter", "author", "J.K. Rowling"),
                Map.of("id", "2", "title", "Hobbit", "author", "J.R.R. Tolkien")
        );
    }
}
