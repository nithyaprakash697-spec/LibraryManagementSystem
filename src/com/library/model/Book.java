package com.library.model;

/**
 * A book in the library.
 * Model class: holds data only, contains NO printing and NO input code.
 */
public class Book {
    private String isbn;
    private String title;
    private String author;
    private String genre;
    private boolean available;

    public Book(String isbn, String title, String author, String genre) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.available = true; // new books are available by default
    }

    // Overloaded constructor: genre is optional
    public Book(String isbn, String title, String author) {
        this(isbn, title, author, "General");
    }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    @Override
    public String toString() {
        return title + " by " + author + " (" + isbn + ")";
    }
}
