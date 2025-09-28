package br.com.fiap.catalogodelivros.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import br.com.fiap.catalogodelivros.model.Book;
import br.com.fiap.catalogodelivros.repository.BookRepository;

@Controller
public class BookController {

    @Autowired
    private BookRepository bookRepository;

    @GetMapping("/books")
    public String listBooks(Model model) {
        model.addAttribute("books", bookRepository.findAll());
        return "books"; // Retorna o nome do arquivo HTML (books.html)
    }

    @GetMapping("/books/new")
    public String showBookForm(Model model) {
        model.addAttribute("book", new Book());
        return "book-form";
    }

    @PostMapping("/books")
    public String saveBook(Book book) {
        bookRepository.save(book);
        return "redirect:/books";
    }
}
