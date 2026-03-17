package com.example.lab06.controller;

import com.example.lab06.entity.Book;
import com.example.lab06.entity.Category;
import com.example.lab06.repository.BookRepository;
import com.example.lab06.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class BookController {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @GetMapping("/")
    public String viewBook(Model model) {
        model.addAttribute("books", bookRepository.findAll());
        model.addAttribute("categories", categoryRepository.findAll());
        return "books";
    }
    @GetMapping("/add")
    public String addBook(Model model) {
        model.addAttribute("book", new Book());
        model.addAttribute("categories", categoryRepository.findAll());
        return "book-form";
    }
    @PostMapping("/save")
    public String saveBook(@ModelAttribute("book") Book formBook,
                           @RequestParam("categoryId") Long categoryId) {
        Book book;
        if (formBook.getId() != null) {
            // 👉 UPDATE
            book = bookRepository.findById(formBook.getId()).orElseThrow();
        } else {
            // 👉 CREATE
            book = new Book();
        }
        book.setTitle(formBook.getTitle());
        book.setAuthor(formBook.getAuthor());
        book.setPrice(formBook.getPrice());
        book.setPublishedYear(formBook.getPublishedYear());

        Category category = categoryRepository.findById(categoryId).orElseThrow();
        book.setCategory(category);

        bookRepository.save(book);

        return "redirect:/";
    }
    @GetMapping("/edit/{id}")
    public String editBook(@PathVariable Long id, Model model) {

        Book book = bookRepository.findById(id).orElseThrow();

        model.addAttribute("book", book);
        model.addAttribute("categories", categoryRepository.findAll());

        return "book-form";
    }
    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id, Model model) {
        bookRepository.deleteById(id);
        return "redirect:/";
    }
    @GetMapping("/search")
    public String searchBook(@RequestParam String search, Model model) {
        List<Book> books = bookRepository.findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(search,search);
        model.addAttribute("books", books);
        return "books";
    }
    @GetMapping("/filter")
    public String filterBook(@RequestParam String category, Model model) {
        List<Book> books = bookRepository.findByCategoryName(category);
        model.addAttribute("books", books);
        return "books";
    }
}
