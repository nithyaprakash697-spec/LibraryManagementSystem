package com.library.ui;

import com.library.util.Validator;

import java.util.Scanner;

/** All keyboard reading lives here. Re-asks until the input is valid. */
public class ConsoleInput {
    private final Scanner scanner;

    public ConsoleInput(Scanner scanner) {
        this.scanner = scanner;
    }

    public String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.hasNextLine() ? scanner.nextLine().trim() : "";
            if (Validator.isNotBlank(line)) {
                return line;
            }
            System.out.println("Input cannot be empty. Try again.");
        }
    }

    public String readIsbn(String prompt) {
        while (true) {
            String isbn = readText(prompt);
            if (Validator.isValidIsbn(isbn)) {
                return isbn;
            }
            System.out.println("Invalid ISBN. Use 10 or 13 digits, hyphens allowed.");
        }
    }

    public String readMemberId(String prompt) {
        while (true) {
            String id = readText(prompt);
            if (Validator.isValidMemberId(id)) {
                return id;
            }
            System.out.println("Invalid ID. Use a letter followed by 3+ digits (example: M001).");
        }
    }

    public String readContact(String prompt) {
        while (true) {
            String contact = readText(prompt);
            if (Validator.isValidContact(contact)) {
                return contact;
            }
            System.out.println("Invalid contact. Use a 10-digit phone number or an email address.");
        }
    }

    public int readMenuChoice(String prompt) {
        System.out.print(prompt);
        String line = scanner.hasNextLine() ? scanner.nextLine().trim() : "0";
        try {
            return Integer.parseInt(line);
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
