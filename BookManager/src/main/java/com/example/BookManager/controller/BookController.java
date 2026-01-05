package com.example.BookManager.controller; // 패키지명 수정됨

import com.example.BookManager.domain.Book;
import com.example.BookManager.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class BookController {

    @Autowired
    private BookRepository bookRepository;

    @GetMapping("/books/new")
    public String newBookForm() {
        return "new";
    }

    @PostMapping("/books/create")
    public String createBook(Book book) {
        bookRepository.save(book);
        return "redirect:/books";
    }

    @GetMapping("/books")
    public String index(Model model) {
        List<Book> bookList = (List<Book>) bookRepository.findAll();
        model.addAttribute("bookList", bookList);
        return "list";
    }
}