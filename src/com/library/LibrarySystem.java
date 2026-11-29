package com.library;

import com.library.repository.BookRepository;
import com.library.repository.MemberRepository;
import com.library.service.FineCalculator;
import com.library.service.Library;
import com.library.ui.ConsoleInput;
import com.library.ui.ConsolePrinter;
import com.library.ui.MenuController;
import com.library.util.SampleDataLoader;

import java.util.Scanner;

/**
 * Entry point. Its only job is to create the objects and connect them.
 * Usage: java com.library.LibrarySystem [sample_data_folder]
 */
public class LibrarySystem {
    public static void main(String[] args) {
        String dataFolder = args.length > 0 ? args[0] : "sample_data";

        Library library = new Library(new BookRepository(), new MemberRepository(), new FineCalculator());
        ConsolePrinter printer = new ConsolePrinter();
        printer.printInfo(new SampleDataLoader(library).load(dataFolder));

        try (Scanner scanner = new Scanner(System.in)) {
            new MenuController(library, new ConsoleInput(scanner), printer).run();
        }
    }
}
