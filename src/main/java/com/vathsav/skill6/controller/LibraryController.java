package com.vathsav.skill6.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;
import com.vathsav.skill6.model.Book;

@RestController
public class LibraryController {

List<Book> books = new ArrayList<>();

@GetMapping("/welcome")
public String welcome(){ return "Welcome to Library"; }

@GetMapping("/count")
public int count(){ return 100; }

@GetMapping("/price")
public double price(){ return 499.99; }

@GetMapping("/books")
public List<String> books(){ return Arrays.asList("Java","Spring","Python"); }

@GetMapping("/books/{id}")
public String book(@PathVariable int id){ return "Book ID: "+id; }

@GetMapping("/search")
public String search(@RequestParam String title){ return "Searching: "+title; }

@GetMapping("/author/{name}")
public String author(@PathVariable String name){ return "Author: "+name; }

@PostMapping("/addbook")
public String addBook(@RequestBody Book book){
books.add(book);
return "Book Added";
}

@GetMapping("/viewbooks")
public List<Book> viewBooks(){ return books; }
}