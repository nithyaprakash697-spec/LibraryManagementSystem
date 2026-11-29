package com.library.ui;

import com.library.model.Book;
import com.library.model.Loan;
import com.library.model.Member;

import java.util.List;

/** All formatted output lives here, so model and service classes stay print-free. */
public class ConsolePrinter {
    private static final String LINE = "-".repeat(40);

    public void printMenu() {
        System.out.println("\n=== LIBRARY MANAGEMENT SYSTEM ===");
        System.out.println("1. Add New Book");
        System.out.println("2. Register New Member");
        System.out.println("3. Display All Books");
        System.out.println("4. Display Available Books");
        System.out.println("5. Search Books");
        System.out.println("6. Borrow Book");
        System.out.println("7. Return Book");
        System.out.println("8. Display Members");
        System.out.println("9. Reports");
        System.out.println("0. Exit");
    }

    public void printHeader(String title) {
        System.out.println("\n=== " + title + " ===");
    }

    public void printSuccess(String message) { System.out.println("[OK] " + message); }

    public void printError(String message) { System.out.println("[ERROR] " + message); }

    public void printInfo(String message) { System.out.println(message); }

    public void printBook(Book book) {
        System.out.println("ISBN: " + book.getIsbn());
        System.out.println("Title: " + book.getTitle());
        System.out.println("Author: " + book.getAuthor());
        System.out.println("Genre: " + book.getGenre());
        System.out.println("Status: " + (book.isAvailable() ? "Available" : "Borrowed"));
        System.out.println(LINE);
    }

    public void printBooks(List<Book> books, String emptyMessage) {
        if (books.isEmpty()) {
            System.out.println(emptyMessage);
            return;
        }
        for (Book book : books) {
            printBook(book);
        }
    }

    public void printMember(Member member) {
        System.out.println("Member ID: " + member.getMemberId());
        System.out.println("Name: " + member.getName());
        System.out.println("Contact: " + member.getContact());
        System.out.println("Books Borrowed: " + member.getBorrowedBooks().size());
        for (Book book : member.getBorrowedBooks()) {
            System.out.println("  - " + book.getTitle());
        }
        System.out.println(LINE);
    }

    public void printMembers(List<Member> members) {
        if (members.isEmpty()) {
            System.out.println("No members registered yet.");
            return;
        }
        for (Member member : members) {
            printMember(member);
        }
    }

    public void printLoanReceipt(Loan loan) {
        System.out.println("Member: " + loan.getMember().getName());
        System.out.println("Book: " + loan.getBook().getTitle());
        System.out.println("Borrowed on: " + loan.getBorrowDate());
        System.out.println("Due Date: " + loan.getDueDate());
    }

    public void printReturnReceipt(Loan loan, double fine) {
        System.out.println("Member: " + loan.getMember().getName());
        System.out.println("Book: " + loan.getBook().getTitle());
        System.out.println("Returned on: " + loan.getReturnDate());
        System.out.println(fine > 0
                ? "Late fine: Rs. " + String.format("%.2f", fine)
                : "Returned on time. No fine.");
    }

    public void printOverdue(List<Loan> overdue, java.time.LocalDate today) {
        if (overdue.isEmpty()) {
            System.out.println("No overdue books.");
            return;
        }
        for (Loan loan : overdue) {
            System.out.println(loan.getBook().getTitle() + " | " + loan.getMember().getName()
                    + " | due " + loan.getDueDate());
        }
    }
}
