package com.example.baikiemtra2804.controller;

import com.example.baikiemtra2804.entity.Book;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("books")
public class BookController {
   private final List<Book> bookList=new ArrayList<>();

    @GetMapping
    public String books(Model model){
        model.addAttribute("bookList",bookList);
        return "book_list";
    }
    @GetMapping("/form")
    public String form(Model model){
        model.addAttribute("bookList",bookList);
        return "form_book";
    }
    @PostMapping("/save")
    public String save(){
        return "redirect:/books";
    }
}
