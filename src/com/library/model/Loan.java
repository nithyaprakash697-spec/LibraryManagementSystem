package com.library.model;

import java.time.LocalDate;

/**
 * One borrowing record: who borrowed which book, when it is due,
 * and when (if ever) it was returned.
 */
public class Loan {
    private final Book book;
    private final Member member;
    private final LocalDate borrowDate;
    private final LocalDate dueDate;
    private LocalDate returnDate; // null while the book is still out

    public Loan(Book book, Member member, LocalDate borrowDate, LocalDate dueDate) {
        this.book = book;
        this.member = member;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
    }

    public Book getBook() { return book; }
    public Member getMember() { return member; }
    public LocalDate getBorrowDate() { return borrowDate; }
    public LocalDate getDueDate() { return dueDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }

    public boolean isActive() { return returnDate == null; }

    public boolean isOverdue(LocalDate today) {
        return isActive() && today.isAfter(dueDate);
    }
}
