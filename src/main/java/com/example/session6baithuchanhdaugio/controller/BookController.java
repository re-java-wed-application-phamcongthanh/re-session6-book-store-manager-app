package com.example.session6baithuchanhdaugio.controller;

import com.example.session6baithuchanhdaugio.model.Book;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/books")
public class BookController {

    private List<Book> getMockBooks() {
        List<Book> books = new ArrayList<>();
        books.add(new Book("1", "Clean Code", "Robert C. Martin", 250000));
        books.add(new Book("2", "Design Patterns", "Gang of Four", 450000));
        books.add(new Book("3", "Effective Java", "Joshua Bloch", 350000));
        books.add(new Book("4", "Head First Java", "Kathy Sierra", 150000));
        return books;
    }

    @GetMapping
    public String listBooks(Model model){
        model.addAttribute("books", getMockBooks());
        return "books/list";
    }


    @GetMapping("/{id}")
    public String bookDetail(@PathVariable("id") String id, Model model){


        Book foundBook = getMockBooks().stream()
                .filter(b -> b.getId().equals(id))
                .findFirst()
                .orElse(null);

        model.addAttribute("book", foundBook);

        return "books/detail";
    }
}