# Testing Evidence

Run: `java -cp out com.library.LibraryTest`
Result: **27 passed, 0 failed** (output saved in `docs/screenshots/test_results.txt`)

| ID | Test case | Expected result |
|---|---|---|
| TC01 | Add 4 books | 4 books stored |
| TC02 | Add book with an existing ISBN | Rejected |
| TC03 | Search "java" | 2 books found |
| TC04 | Search "CORMEN" (capital letters) | 1 book found |
| TC05 | Search "zzz" | No results |
| TC06 | Search title "java" + author "bloch" | 1 book found |
| TC07 | Borrow a book | Book becomes unavailable |
| TC08 | Check due date | Borrow date + 14 days |
| TC09 | Member borrowed list after borrow | 1 book |
| TC10 | Return a book | Book available again |
| TC11 | Member borrowed list after return | Empty |
| TC12 | Borrow a book that is already borrowed | Rejected |
| TC13 | Borrow a 4th book | Rejected (limit 3) |
| TC14 | Return a book the member never borrowed | Rejected |
| TC15 | Return 6 days late | Fine = Rs. 30 |
| TC16 | Return on the due date | Fine = Rs. 0 |
| TC17 | Overdue check on the due date | Not overdue |
| TC18 | Overdue check one day later | Overdue |
| TC19 | ISBN `978-3-16-148410-0` | Valid |
| TC20 | ISBN `12-ab` | Invalid |
| TC21 | Member ID `M001` | Valid |
| TC22 | Member ID `001` | Invalid |
| TC23 | Contact `9876543210` | Valid |
| TC24 | Contact `a.b@example.com` | Valid |
| TC25 | Contact `12345` | Invalid |
| TC26 | Borrow with unknown member ID | Rejected |
| TC27 | Borrow with unknown ISBN | Rejected |

## Manual testing
A full menu session (add book, register member, search, borrow, borrow again, return, members, reports,
duplicate ISBN, invalid menu choice) is saved in `docs/screenshots/sample_run_output.txt`.
