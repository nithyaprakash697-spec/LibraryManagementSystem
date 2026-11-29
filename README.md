# Library Management System (Java, OOP)

A console-based Library Management System built for **Week 3: Object-Oriented Programming Basics**.
It uses classes and objects, constructors and method overloading, access modifiers, encapsulation,
and basic class relationships. This is the **Advanced version** (borrow/return, due dates, fines, reports).

## Project Goals
- Model a real library with `Book`, `Member`, `Loan` and `Library` classes
- Protect data with private fields and public getters and setters
- Borrow and return books with availability checks
- Search books by title or author
- Calculate due dates, late fines and reports
- Keep the code **modular**: every class has one clear job

## Features
| Feature | Where it is implemented |
|---|---|
| Add books, register members | `Library.addBook`, `Library.registerMember` |
| Duplicate and validity checks | `Library`, `Validator` |
| Borrow and return (max 3 books per member) | `Library.borrowBook`, `Library.returnBook` |
| Search by title or author (overloaded) | `Library.searchBooks(keyword)` and `searchBooks(title, author)` |
| Due date (14 days) and fine (Rs. 5 per late day) | `FineCalculator` |
| Reports: totals, active loans, overdue, fines | `MenuController.showReports` |
| Menu-driven interface with input validation | `MenuController`, `ConsoleInput` |
| Sample data loaded from CSV files | `SampleDataLoader`, `sample_data/` |

## Setup Instructions
**Requirement:** JDK 11 or newer (`javac -version` should work).

From the project root folder:

**Windows (Command Prompt)**
```
dir /s /b src\*.java > sources.txt
javac -d out @sources.txt
java -cp out com.library.LibrarySystem
```

**Mac / Linux**
```
javac -d out $(find src -name "*.java")
java -cp out com.library.LibrarySystem
```

The program reads `sample_data/books.csv` and `sample_data/members.csv` from the folder you run it in.
To use another folder: `java -cp out com.library.LibrarySystem path/to/folder`

**Run the tests**
```
javac -d out $(find src test -name "*.java")
java -cp out com.library.LibraryTest
```

## Code Structure
```
LibraryManagementSystem/
├── README.md
├── src/com/library/
│   ├── LibrarySystem.java          Main class: creates objects and connects them
│   ├── model/                      Data only
│   │   ├── Book.java
│   │   ├── Member.java
│   │   └── Loan.java
│   ├── repository/                 Storage of objects
│   │   ├── BookRepository.java
│   │   └── MemberRepository.java
│   ├── service/                    Business rules
│   │   ├── Library.java
│   │   └── FineCalculator.java
│   ├── ui/                         Everything the user sees or types
│   │   ├── MenuController.java
│   │   ├── ConsoleInput.java
│   │   └── ConsolePrinter.java
│   ├── util/
│   │   ├── Validator.java
│   │   └── SampleDataLoader.java
│   └── exception/
│       └── LibraryException.java
├── test/com/library/LibraryTest.java
├── sample_data/  (books.csv, members.csv)
└── docs/         (class diagram, UML, architecture, modularity, testing, screenshots)
```

## Technical Details
**Architecture:** four layers. `ui` talks to `service`, `service` talks to `repository`, and all of them use `model`.
No layer reaches backwards, and only the `ui` package prints or reads input.

**Data structures:**
- `LinkedHashMap<String, Book>` and `LinkedHashMap<String, Member>`: fast lookup by ISBN or member ID, and books stay in the order they were added
- `ArrayList<Loan>`: the history of all borrowings, used for due dates, overdue and fines
- `List<Book>` inside `Member`: books currently borrowed (exposed only as a read-only list)

**Algorithms:**
- Search: loop through all books and check `contains` on the lowercase title and author
- Borrow: find member, find book, check availability, check limit, then update book, member and loan record
- Fine: `days late x Rs. 5`, where days late = return date minus due date (zero if on time)

**OOP concepts used:** encapsulation (private fields, read-only borrowed list), constructor overloading (`Book`),
method overloading (`searchBooks`, `borrowBook`, `returnBook`), the `this` keyword, getters and setters,
a custom exception, and class relationships (association, aggregation).

## Visual Documentation
- Class diagram and UML: `docs/class_diagram.md` (Mermaid) and `docs/class_diagram.puml` (PlantUML)
- System architecture: `docs/architecture.md`
- Sample run output: `docs/screenshots/sample_run_output.txt`
- Add your own real screenshots in `docs/screenshots/` (see the note in that folder)

## Testing Evidence
27 test cases covering add, duplicate, search, borrow, return, limits, fines, overdue and validation.
Results: `docs/screenshots/test_results.txt`. Full list: `docs/testing.md`.

## Modularity
How this project responds to the mentor feedback is explained in `docs/modularity_improvements.md`.
