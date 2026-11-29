# Modularity Improvements

**Mentor feedback on the previous submission:** "Conceptual understanding is visible. Improve modularity in future submissions."

This document shows what was changed in this project to act on that feedback.

| Problem in a typical single-file solution | What this project does instead |
|---|---|
| Everything in one big class or one big `main` method | 14 small classes in 6 packages, each with one job |
| Classes print their own output (`displayInfo()` inside `Book`) | Model classes hold data only; all printing is in `ConsolePrinter` |
| Menu code mixed with business rules | `MenuController` only asks and shows; `Library` decides |
| `Scanner` calls and validation repeated everywhere | One `ConsoleInput` class and one `Validator` class |
| One huge `switch` with all code inside each case | Each menu option calls its own small method |
| Storage logic mixed with rules | `BookRepository` and `MemberRepository` can be replaced (for example by a file or database) without touching `Library` |
| Fine formula hidden inside return logic | Separate `FineCalculator` class |
| Hard-coded sample data in `main` | CSV files in `sample_data/` loaded by `SampleDataLoader` |
| Errors shown with `System.out` deep inside methods | `LibraryException` is thrown and handled in one place (the UI) |
| Hard to test | Date can be passed in (`borrowBook(id, isbn, date)`), so 27 tests run without the keyboard |

## Self-check: single responsibility
| Class | Its one job |
|---|---|
| Book / Member / Loan | Hold data |
| BookRepository / MemberRepository | Store and find objects |
| Library | Apply library rules |
| FineCalculator | Calculate fines |
| Validator | Check input formats |
| ConsoleInput | Read from keyboard |
| ConsolePrinter | Print to screen |
| MenuController | Connect menu choices to Library |
| SampleDataLoader | Read CSV files |
| LibrarySystem | Start the program |

## Package rules used
- `ui` -> `service` -> `repository` -> `model` (one direction only)
- No class in `model` imports anything from another layer
