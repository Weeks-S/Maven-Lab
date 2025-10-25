package com.enigmacamp.maven;

import java.util.*;

public class BookRepo {
    private final List<Book> books = new ArrayList<Book>();

    public void create(Book book) {
        books.add(book);
    }
    public List<Book> list() {
        return new ArrayList<>(books);
    }

}
