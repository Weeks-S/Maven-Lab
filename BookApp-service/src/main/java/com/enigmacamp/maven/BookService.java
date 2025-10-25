package com.enigmacamp.maven;

import java.util.List;

public class BookService {
    BookRepo bookRepo;

    public BookService(BookRepo bookRepo) {
        this.bookRepo = bookRepo;
    }

    public void createNewBook(Book book) {
        this.bookRepo.create(book);
    }

    public List<Book> findAllBooks() {
        return this.bookRepo.list();
    }
}
