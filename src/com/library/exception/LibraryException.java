package com.library.exception;

/**
 * Single custom exception for every business-rule failure
 * (duplicate ISBN, book not available, member not found, ...).
 * The UI layer catches it and shows the message to the user.
 */
public class LibraryException extends Exception {
    public LibraryException(String message) {
        super(message);
    }
}
