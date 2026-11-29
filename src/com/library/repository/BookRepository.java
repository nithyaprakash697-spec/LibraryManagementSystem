package com.library.repository;

import com.library.model.Book;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Storage for books. Knows HOW books are stored (a map keyed by ISBN),
 * and nothing about borrowing rules. If we later move to a file or database,
 * only this class changes.
 */
public class BookRepository {
    private final Map<String, Book> books = new LinkedHashMap<>();

    public void save(Book book) { books.put(book.getIsbn(), book); }

    public Book findByIsbn(String isbn) { return books.get(isbn); }

    public boolean exists(String isbn) { return books.containsKey(isbn); }

    public List<Book> findAll() { return new ArrayList<>(books.values()); }
}
