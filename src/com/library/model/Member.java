package com.library.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * A library member. Keeps the list of books currently borrowed.
 * The list is private and only a read-only copy is exposed (data hiding).
 */
public class Member {
    public static final int MAX_BOOKS = 3;

    private String memberId;
    private String name;
    private String contact;
    private final List<Book> borrowedBooks;

    public Member(String memberId, String name, String contact) {
        this.memberId = memberId;
        this.name = name;
        this.contact = contact;
        this.borrowedBooks = new ArrayList<>();
    }

    public String getMemberId() { return memberId; }
    public void setMemberId(String memberId) { this.memberId = memberId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getContact() { return contact; }
    public void setContact(String contact) { this.contact = contact; }

    /** Read-only view: callers cannot change the list directly. */
    public List<Book> getBorrowedBooks() {
        return Collections.unmodifiableList(borrowedBooks);
    }

    public boolean hasReachedLimit() {
        return borrowedBooks.size() >= MAX_BOOKS;
    }

    public boolean hasBorrowed(Book book) {
        return borrowedBooks.contains(book);
    }

    // Only the service layer should call these two (it checks all the rules first).
    public void addBorrowedBook(Book book) { borrowedBooks.add(book); }
    public void removeBorrowedBook(Book book) { borrowedBooks.remove(book); }

    @Override
    public String toString() {
        return name + " (" + memberId + ")";
    }
}
