package com.library.ui;

import com.library.exception.LibraryException;
import com.library.model.Book;
import com.library.model.Loan;
import com.library.model.Member;
import com.library.service.Library;

import java.time.LocalDate;
import java.util.List;

/**
 * Connects the menu to the Library. Each menu option has its own small method,
 * and this class holds no business rules (those are in Library).
 */
public class MenuController {
    private final Library library;
    private final ConsoleInput input;
    private final ConsolePrinter printer;

    public MenuController(Library library, ConsoleInput input, ConsolePrinter printer) {
        this.library = library;
        this.input = input;
        this.printer = printer;
    }

    public void run() {
        boolean running = true;
        while (running) {
            printer.printMenu();
            int choice = input.readMenuChoice("Enter your choice: ");
            running = handle(choice);
        }
        printer.printInfo("\nThank you for using the Library Management System. Goodbye!");
    }

    /** Returns false when the user chooses to exit. */
    private boolean handle(int choice) {
        switch (choice) {
            case 1: addBook(); break;
            case 2: registerMember(); break;
            case 3: showAllBooks(); break;
            case 4: showAvailableBooks(); break;
            case 5: searchBooks(); break;
            case 6: borrowBook(); break;
            case 7: returnBook(); break;
            case 8: showMembers(); break;
            case 9: showReports(); break;
            case 0: return false;
            default: printer.printError("Invalid choice. Please enter a number from 0 to 9.");
        }
        return true;
    }

    private void addBook() {
        printer.printHeader("ADD NEW BOOK");
        String isbn = input.readIsbn("Enter ISBN: ");
        String title = input.readText("Enter Title: ");
        String author = input.readText("Enter Author: ");
        String genre = input.readText("Enter Genre: ");
        try {
            library.addBook(new Book(isbn, title, author, genre));
            printer.printSuccess("Book added successfully!");
        } catch (LibraryException e) {
            printer.printError(e.getMessage());
        }
    }

    private void registerMember() {
        printer.printHeader("REGISTER NEW MEMBER");
        String id = input.readMemberId("Enter Member ID (example M001): ");
        String name = input.readText("Enter Name: ");
        String contact = input.readContact("Enter Contact (phone or email): ");
        try {
            library.registerMember(new Member(id, name, contact));
            printer.printSuccess("Member registered successfully!");
        } catch (LibraryException e) {
            printer.printError(e.getMessage());
        }
    }

    private void showAllBooks() {
        printer.printHeader("ALL BOOKS");
        printer.printBooks(library.getAllBooks(), "No books in library!");
    }

    private void showAvailableBooks() {
        printer.printHeader("AVAILABLE BOOKS");
        printer.printBooks(library.getAvailableBooks(), "No books available at the moment!");
    }

    private void searchBooks() {
        printer.printHeader("SEARCH BOOKS");
        String keyword = input.readText("Enter title or author keyword: ");
        List<Book> results = library.searchBooks(keyword);
        printer.printInfo("\nSearch Results:");
        printer.printBooks(results, "No books matched \"" + keyword + "\".");
    }

    private void borrowBook() {
        printer.printHeader("BORROW BOOK");
        String memberId = input.readMemberId("Enter Member ID: ");
        String isbn = input.readIsbn("Enter Book ISBN: ");
        try {
            Loan loan = library.borrowBook(memberId, isbn);
            printer.printSuccess("Book borrowed successfully!");
            printer.printLoanReceipt(loan);
        } catch (LibraryException e) {
            printer.printError(e.getMessage());
        }
    }

    private void returnBook() {
        printer.printHeader("RETURN BOOK");
        String memberId = input.readMemberId("Enter Member ID: ");
        String isbn = input.readIsbn("Enter Book ISBN: ");
        try {
            Loan loan = library.returnBook(memberId, isbn);
            printer.printSuccess("Book returned successfully!");
            printer.printReturnReceipt(loan, library.calculateFine(loan));
        } catch (LibraryException e) {
            printer.printError(e.getMessage());
        }
    }

    private void showMembers() {
        printer.printHeader("ALL MEMBERS");
        printer.printMembers(library.getAllMembers());
    }

    private void showReports() {
        LocalDate today = LocalDate.now();
        printer.printHeader("LIBRARY REPORT (" + today + ")");
        int total = library.getAllBooks().size();
        int available = library.getAvailableBooks().size();
        printer.printInfo("Total books:      " + total);
        printer.printInfo("Available books:  " + available);
        printer.printInfo("Borrowed books:   " + (total - available));
        printer.printInfo("Total members:    " + library.getAllMembers().size());
        printer.printInfo("Active loans:     " + library.getActiveLoans().size());
        printer.printInfo("Fines collected:  Rs. " + String.format("%.2f", library.getTotalFinesCollected()));
        printer.printInfo("\nOverdue books:");
        printer.printOverdue(library.getOverdueLoans(today), today);
    }
}
