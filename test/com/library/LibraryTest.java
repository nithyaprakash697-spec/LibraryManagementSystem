package com.library;

import com.library.exception.LibraryException;
import com.library.model.Book;
import com.library.model.Loan;
import com.library.model.Member;
import com.library.repository.BookRepository;
import com.library.repository.MemberRepository;
import com.library.service.FineCalculator;
import com.library.service.Library;
import com.library.util.Validator;

import java.time.LocalDate;

/**
 * Plain-Java test runner (no external libraries needed).
 * Run: java -cp out com.library.LibraryTest
 */
public class LibraryTest {
    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) throws Exception {
        testAddBookAndDuplicate();
        testSearch();
        testBorrowAndReturn();
        testBorrowUnavailableBook();
        testBorrowLimit();
        testReturnNotBorrowed();
        testFineCalculation();
        testOverdueReport();
        testValidator();
        testUnknownMemberAndBook();

        System.out.println("\nResult: " + passed + " passed, " + failed + " failed");
        if (failed > 0) {
            System.exit(1);
        }
    }

    private static Library newLibrary() throws LibraryException {
        Library lib = new Library(new BookRepository(), new MemberRepository(), new FineCalculator());
        lib.addBook(new Book("978-3-16-148410-0", "Java Programming Guide", "John Smith", "Programming"));
        lib.addBook(new Book("978-0-13-468599-1", "Effective Java", "Joshua Bloch", "Programming"));
        lib.addBook(new Book("978-0-262-03384-8", "Introduction to Algorithms", "Thomas Cormen", "Computer Science"));
        lib.addBook(new Book("978-1-56619-909-4", "Clean Code", "Robert Martin", "Programming"));
        lib.registerMember(new Member("M001", "Alice Johnson", "9876543210"));
        lib.registerMember(new Member("M002", "Rahul Kumar", "rahul@example.com"));
        return lib;
    }

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS  " + name);
        } else {
            failed++;
            System.out.println("FAIL  " + name);
        }
    }

    private static void testAddBookAndDuplicate() throws Exception {
        Library lib = newLibrary();
        check("TC01 books are added", lib.getAllBooks().size() == 4);
        boolean rejected = false;
        try {
            lib.addBook(new Book("978-3-16-148410-0", "Duplicate", "X", "Y"));
        } catch (LibraryException e) {
            rejected = true;
        }
        check("TC02 duplicate ISBN is rejected", rejected);
    }

    private static void testSearch() throws Exception {
        Library lib = newLibrary();
        check("TC03 search by title finds 2 'java' books", lib.searchBooks("java").size() == 2);
        check("TC04 search by author is case-insensitive", lib.searchBooks("CORMEN").size() == 1);
        check("TC05 search with no match returns empty", lib.searchBooks("zzz").isEmpty());
        check("TC06 overloaded search (title + author)", lib.searchBooks("java", "bloch").size() == 1);
    }

    private static void testBorrowAndReturn() throws Exception {
        Library lib = newLibrary();
        LocalDate day = LocalDate.of(2026, 11, 1);
        Loan loan = lib.borrowBook("M001", "978-3-16-148410-0", day);
        check("TC07 borrow makes book unavailable", !lib.findBook("978-3-16-148410-0").isAvailable());
        check("TC08 due date is 14 days later", loan.getDueDate().equals(day.plusDays(14)));
        check("TC09 member list updated", lib.findMember("M001").getBorrowedBooks().size() == 1);
        lib.returnBook("M001", "978-3-16-148410-0", day.plusDays(5));
        check("TC10 return makes book available again", lib.findBook("978-3-16-148410-0").isAvailable());
        check("TC11 member list cleared after return", lib.findMember("M001").getBorrowedBooks().isEmpty());
    }

    private static void testBorrowUnavailableBook() throws Exception {
        Library lib = newLibrary();
        lib.borrowBook("M001", "978-3-16-148410-0");
        boolean rejected = false;
        try {
            lib.borrowBook("M002", "978-3-16-148410-0");
        } catch (LibraryException e) {
            rejected = true;
        }
        check("TC12 borrowing an unavailable book is rejected", rejected);
    }

    private static void testBorrowLimit() throws Exception {
        Library lib = newLibrary();
        lib.borrowBook("M001", "978-3-16-148410-0");
        lib.borrowBook("M001", "978-0-13-468599-1");
        lib.borrowBook("M001", "978-0-262-03384-8");
        boolean rejected = false;
        try {
            lib.borrowBook("M001", "978-1-56619-909-4");
        } catch (LibraryException e) {
            rejected = true;
        }
        check("TC13 4th book is rejected (limit is 3)", rejected);
    }

    private static void testReturnNotBorrowed() throws Exception {
        Library lib = newLibrary();
        boolean rejected = false;
        try {
            lib.returnBook("M001", "978-3-16-148410-0");
        } catch (LibraryException e) {
            rejected = true;
        }
        check("TC14 returning a book not borrowed is rejected", rejected);
    }

    private static void testFineCalculation() throws Exception {
        Library lib = newLibrary();
        LocalDate day = LocalDate.of(2026, 11, 1);
        lib.borrowBook("M001", "978-3-16-148410-0", day);
        Loan late = lib.returnBook("M001", "978-3-16-148410-0", day.plusDays(20)); // 6 days late
        check("TC15 fine = 6 days x Rs. 5 = Rs. 30", lib.calculateFine(late) == 30.0);

        lib.borrowBook("M002", "978-0-13-468599-1", day);
        Loan onTime = lib.returnBook("M002", "978-0-13-468599-1", day.plusDays(14));
        check("TC16 no fine when returned on due date", lib.calculateFine(onTime) == 0.0);
    }

    private static void testOverdueReport() throws Exception {
        Library lib = newLibrary();
        LocalDate day = LocalDate.of(2026, 11, 1);
        lib.borrowBook("M001", "978-3-16-148410-0", day);
        check("TC17 not overdue on due date", lib.getOverdueLoans(day.plusDays(14)).isEmpty());
        check("TC18 overdue one day after due date", lib.getOverdueLoans(day.plusDays(15)).size() == 1);
    }

    private static void testValidator() {
        check("TC19 valid ISBN-13 accepted", Validator.isValidIsbn("978-3-16-148410-0"));
        check("TC20 invalid ISBN rejected", !Validator.isValidIsbn("12-ab"));
        check("TC21 valid member ID accepted", Validator.isValidMemberId("M001"));
        check("TC22 invalid member ID rejected", !Validator.isValidMemberId("001"));
        check("TC23 phone contact accepted", Validator.isValidContact("9876543210"));
        check("TC24 email contact accepted", Validator.isValidContact("a.b@example.com"));
        check("TC25 bad contact rejected", !Validator.isValidContact("12345"));
    }

    private static void testUnknownMemberAndBook() throws Exception {
        Library lib = newLibrary();
        boolean memberRejected = false;
        boolean bookRejected = false;
        try {
            lib.borrowBook("M999", "978-3-16-148410-0");
        } catch (LibraryException e) {
            memberRejected = true;
        }
        try {
            lib.borrowBook("M001", "978-0-00-000000-0");
        } catch (LibraryException e) {
            bookRejected = true;
        }
        check("TC26 unknown member is rejected", memberRejected);
        check("TC27 unknown book is rejected", bookRejected);
    }
}
