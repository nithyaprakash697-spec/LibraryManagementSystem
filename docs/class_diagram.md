# Class Diagram

Paste this into any Mermaid viewer (GitHub shows it automatically).

```mermaid
classDiagram
    class Book {
        -String isbn
        -String title
        -String author
        -String genre
        -boolean available
        +Book(isbn, title, author, genre)
        +Book(isbn, title, author)
        +getIsbn() String
        +getTitle() String
        +getAuthor() String
        +getGenre() String
        +isAvailable() boolean
        +setAvailable(boolean)
    }
    class Member {
        -String memberId
        -String name
        -String contact
        -List~Book~ borrowedBooks
        +MAX_BOOKS int
        +getBorrowedBooks() List~Book~
        +hasReachedLimit() boolean
        +hasBorrowed(Book) boolean
        +addBorrowedBook(Book)
        +removeBorrowedBook(Book)
    }
    class Loan {
        -Book book
        -Member member
        -LocalDate borrowDate
        -LocalDate dueDate
        -LocalDate returnDate
        +isActive() boolean
        +isOverdue(LocalDate) boolean
    }
    class Library {
        -List~Loan~ loans
        +addBook(Book)
        +registerMember(Member)
        +searchBooks(String) List~Book~
        +searchBooks(String, String) List~Book~
        +borrowBook(String, String) Loan
        +returnBook(String, String) Loan
        +calculateFine(Loan) double
        +getOverdueLoans(LocalDate) List~Loan~
    }
    class BookRepository {
        -Map~String,Book~ books
        +save(Book)
        +findByIsbn(String) Book
        +findAll() List~Book~
    }
    class MemberRepository {
        -Map~String,Member~ members
        +save(Member)
        +findById(String) Member
        +findAll() List~Member~
    }
    class FineCalculator {
        +LOAN_DAYS int
        +FINE_PER_DAY double
        +calculate(LocalDate, LocalDate) double
    }
    class LibraryException
    class MenuController
    class ConsoleInput
    class ConsolePrinter
    class Validator
    class SampleDataLoader
    class LibrarySystem

    Library o-- BookRepository
    Library o-- MemberRepository
    Library --> FineCalculator
    Library "1" o-- "*" Loan
    Loan --> Book
    Loan --> Member
    Member "1" o-- "0..3" Book : borrowedBooks
    Library ..> LibraryException : throws
    MenuController --> Library
    MenuController --> ConsoleInput
    MenuController --> ConsolePrinter
    ConsoleInput ..> Validator
    SampleDataLoader --> Library
    LibrarySystem ..> MenuController : creates
```

## Relationships in plain words
- **Aggregation** (hollow diamond): `Library` has repositories and loans; `Member` has borrowed books. The parts can exist on their own.
- **Association** (arrow): `Loan` points to one `Book` and one `Member`; `MenuController` uses `Library`.
- **Dependency** (dotted): `Library` throws `LibraryException`; `ConsoleInput` uses `Validator`.
