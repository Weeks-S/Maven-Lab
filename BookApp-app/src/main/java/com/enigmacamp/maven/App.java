package com.enigmacamp.maven;

import com.google.gson.Gson;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        Gson gson = new Gson();

        BookRepo bookRepo = new BookRepo();
        BookService bookService = new BookService(bookRepo);
        bookService.createNewBook(new Book("Laskar Pelangi", "Andrea Hirata"));
        bookService.borrowBook(new User("Wik"), "Laskar Pelangi")
        bookService.createNewBook(new Book("Gadis Kretek", "Ratih Kumala"));

        System.out.println(gson.toJson(bookService.findAllBooks()));
    }
}
