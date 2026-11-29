package com.library.service;

import com.library.exception.LibraryException;
import com.library.model.Book;
import com.library.model.Loan;
import com.library.model.Member;
import com.library.repository.BookRepository;
import com.library.repository.MemberRepository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * The Library class: all business rules live here.
 * It manages books and members (through repositories) and the borrow/return flow.
 * It never prints and never reads keyboard input.
 */
public class Library {
    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;
    private final FineCalculator fineCalculator;
    private final List<Loan> loans = new ArrayList<>();

    public Library(BookRepository bookRepository, MemberRepository memberRepository,
                   FineCalculator fineCalculator) {
        this.bookRepository = bookRepository;
        this.memberRepository = memberRepository;
        this.fineCalculator = fineCalculator;
    }

    // ---------- Books and members ----------

    public void addBook(Book book) throws LibraryException {
        if (bookRepository.exists(book.getIsbn())) {
            throw new LibraryException("A book with ISBN " + book.getIsbn() + " already exists.");
        }
        bookRepository.save(book);
    }

    public void registerMember(Member member) throws LibraryException {
        if (memberRepository.exists(member.getMemberId())) {
            throw new LibraryException("Member ID " + member.getMemberId() + " is already registered.");
        }
        memberRepository.save(member);
    }

    public Book findBook(String isbn) throws LibraryException {
        Book book = bookRepository.findByIsbn(isbn);
        if (book == null) {
            throw new LibraryException("No book found with ISBN " + isbn + ".");
        }
        return book;
    }

    public Member findMember(String memberId) throws LibraryException {
        Member member = memberRepository.findById(memberId);
        if (member == null) {
            throw new LibraryException("No member found with ID " + memberId + ".");
        }
        return member;
    }

    public List<Book> getAllBooks() { return bookRepository.findAll(); }

    public List<Book> getAvailableBooks() {
        List<Book> result = new ArrayList<>();
        for (Book book : bookRepository.findAll()) {
            if (book.isAvailable()) {
                result.add(book);
            }
        }
        return result;
    }

    public List<Member> getAllMembers() { return memberRepository.findAll(); }

    // ---------- Search (method overloading: keyword, or title + author) ----------

    /** Search by keyword in title OR author (case-insensitive). */
    public List<Book> searchBooks(String keyword) {
        String key = keyword.toLowerCase();
        List<Book> results = new ArrayList<>();
        for (Book book : bookRepository.findAll()) {
            if (book.getTitle().toLowerCase().contains(key)
                    || book.getAuthor().toLowerCase().contains(key)) {
                results.add(book);
            }
        }
        return results;
    }

    /** Search where BOTH the title part and the author part must match. */
    public List<Book> searchBooks(String titlePart, String authorPart) {
        String t = titlePart.toLowerCase();
        String a = authorPart.toLowerCase();
        List<Book> results = new ArrayList<>();
        for (Book book : bookRepository.findAll()) {
            if (book.getTitle().toLowerCase().contains(t)
                    && book.getAuthor().toLowerCase().contains(a)) {
                results.add(book);
            }
        }
        return results;
    }

    // ---------- Borrow and return ----------

    public Loan borrowBook(String memberId, String isbn) throws LibraryException {
        return borrowBook(memberId, isbn, LocalDate.now());
    }

    /** Date can be passed in, which makes the logic easy to test. */
    public Loan borrowBook(String memberId, String isbn, LocalDate today) throws LibraryException {
        Member member = findMember(memberId);
        Book book = findBook(isbn);

        if (!book.isAvailable()) {
            throw new LibraryException("\"" + book.getTitle() + "\" is already borrowed.");
        }
        if (member.hasReachedLimit()) {
            throw new LibraryException(member.getName() + " has reached the limit of "
                    + Member.MAX_BOOKS + " books.");
        }

        book.setAvailable(false);
        member.addBorrowedBook(book);
        Loan loan = new Loan(book, member, today, today.plusDays(FineCalculator.LOAN_DAYS));
        loans.add(loan);
        return loan;
    }

    public Loan returnBook(String memberId, String isbn) throws LibraryException {
        return returnBook(memberId, isbn, LocalDate.now());
    }

    public Loan returnBook(String memberId, String isbn, LocalDate today) throws LibraryException {
        Member member = findMember(memberId);
        Book book = findBook(isbn);

        if (!member.hasBorrowed(book)) {
            throw new LibraryException(member.getName() + " has not borrowed \"" + book.getTitle() + "\".");
        }

        Loan loan = findActiveLoan(member, book);
        loan.setReturnDate(today);
        book.setAvailable(true);
        member.removeBorrowedBook(book);
        return loan;
    }

    public double calculateFine(Loan loan) {
        if (loan.getReturnDate() == null) {
            return 0.0;
        }
        return fineCalculator.calculate(loan.getDueDate(), loan.getReturnDate());
    }

    // ---------- Reports ----------

    public List<Loan> getActiveLoans() {
        List<Loan> result = new ArrayList<>();
        for (Loan loan : loans) {
            if (loan.isActive()) {
                result.add(loan);
            }
        }
        return result;
    }

    public List<Loan> getOverdueLoans(LocalDate today) {
        List<Loan> result = new ArrayList<>();
        for (Loan loan : loans) {
            if (loan.isOverdue(today)) {
                result.add(loan);
            }
        }
        return result;
    }

    public double getTotalFinesCollected() {
        double total = 0;
        for (Loan loan : loans) {
            total += calculateFine(loan);
        }
        return total;
    }

    private Loan findActiveLoan(Member member, Book book) throws LibraryException {
        for (Loan loan : loans) {
            if (loan.isActive() && loan.getMember() == member && loan.getBook() == book) {
                return loan;
            }
        }
        throw new LibraryException("No active loan found for this book and member.");
    }
}
