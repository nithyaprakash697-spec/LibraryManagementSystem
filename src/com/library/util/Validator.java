package com.library.util;

/** Input checks in one place, so no other class repeats validation code. */
public final class Validator {
    private Validator() { }

    public static boolean isNotBlank(String text) {
        return text != null && !text.trim().isEmpty();
    }

    /** ISBN-10 or ISBN-13: digits with optional hyphens (or a trailing X for ISBN-10). */
    public static boolean isValidIsbn(String isbn) {
        if (!isNotBlank(isbn)) {
            return false;
        }
        String digits = isbn.replace("-", "");
        return digits.matches("\\d{13}|\\d{9}[\\dXx]");
    }

    public static boolean isValidMemberId(String id) {
        return isNotBlank(id) && id.matches("[A-Za-z]\\d{3,}");
    }

    /** A 10-digit phone number or a simple email address. */
    public static boolean isValidContact(String contact) {
        if (!isNotBlank(contact)) {
            return false;
        }
        return contact.matches("\\d{10}") || contact.matches("[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+");
    }
}
