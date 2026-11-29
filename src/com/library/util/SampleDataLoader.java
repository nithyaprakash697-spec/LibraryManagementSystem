package com.library.util;

import com.library.exception.LibraryException;
import com.library.model.Book;
import com.library.model.Member;
import com.library.service.Library;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/** Loads books and members from the CSV files in sample_data/. */
public class SampleDataLoader {
    private final Library library;

    public SampleDataLoader(Library library) {
        this.library = library;
    }

    /** Returns a short status message for the UI to show. */
    public String load(String folder) {
        int books = loadBooks(Paths.get(folder, "books.csv"));
        int members = loadMembers(Paths.get(folder, "members.csv"));
        if (books < 0 || members < 0) {
            return "Sample data not found in '" + folder + "'. Starting with an empty library.";
        }
        return "Loaded " + books + " books and " + members + " members from sample data.";
    }

    private int loadBooks(Path file) {
        if (!Files.exists(file)) {
            return -1;
        }
        int count = 0;
        try (BufferedReader reader = Files.newBufferedReader(file)) {
            reader.readLine(); // skip header row
            String line;
            while ((line = reader.readLine()) != null) {
                String[] p = line.split(",");
                if (p.length == 4) {
                    try {
                        library.addBook(new Book(p[0].trim(), p[1].trim(), p[2].trim(), p[3].trim()));
                        count++;
                    } catch (LibraryException e) {
                        // duplicate row in file: skip it
                    }
                }
            }
        } catch (IOException e) {
            return -1;
        }
        return count;
    }

    private int loadMembers(Path file) {
        if (!Files.exists(file)) {
            return -1;
        }
        int count = 0;
        try (BufferedReader reader = Files.newBufferedReader(file)) {
            reader.readLine(); // skip header row
            String line;
            while ((line = reader.readLine()) != null) {
                String[] p = line.split(",");
                if (p.length == 3) {
                    try {
                        library.registerMember(new Member(p[0].trim(), p[1].trim(), p[2].trim()));
                        count++;
                    } catch (LibraryException e) {
                        // duplicate row in file: skip it
                    }
                }
            }
        } catch (IOException e) {
            return -1;
        }
        return count;
    }
}
