# System Architecture

## Layers

```
+--------------------------------------------------------------+
|  LibrarySystem (main)   creates objects and connects them     |
+--------------------------------------------------------------+
                              |
+--------------------------------------------------------------+
|  UI layer         MenuController, ConsoleInput, ConsolePrinter|
|  (what the user sees and types)                               |
+--------------------------------------------------------------+
                              |
+--------------------------------------------------------------+
|  Service layer    Library, FineCalculator                     |
|  (all business rules)                                         |
+--------------------------------------------------------------+
                              |
+--------------------------------------------------------------+
|  Repository layer BookRepository, MemberRepository            |
|  (where objects are stored)                                   |
+--------------------------------------------------------------+
                              |
+--------------------------------------------------------------+
|  Model layer      Book, Member, Loan                          |
|  (plain data, used by every layer above)                      |
+--------------------------------------------------------------+

Support packages: util (Validator, SampleDataLoader), exception (LibraryException)
```

## Rules between layers
1. Only the `ui` package uses `System.out` and `Scanner`.
2. `service` never prints; it returns results or throws `LibraryException`.
3. `repository` only stores and finds; it never decides who may borrow.
4. `model` classes know nothing about other layers.

## Flow of one action: "Borrow a book"
```
User types option 6
   -> MenuController.borrowBook()        asks for Member ID and ISBN (ConsoleInput validates format)
   -> Library.borrowBook(memberId, isbn) finds member and book (repositories),
                                         checks available + limit, updates objects, creates Loan
   -> returns Loan (or throws LibraryException)
   -> ConsolePrinter.printLoanReceipt()  or  printError(message)
```

## Why this design
- A change to one concern (for example, saving to a file) touches one package only.
- Business rules can be tested without the keyboard (see `LibraryTest`).
- Each class is small and has a single job.
