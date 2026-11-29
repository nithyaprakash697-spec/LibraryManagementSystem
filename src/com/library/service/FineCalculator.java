package com.library.service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/** One job only: work out the late fine. Easy to change or test on its own. */
public class FineCalculator {
    public static final int LOAN_DAYS = 14;
    public static final double FINE_PER_DAY = 5.0; // Rs. per late day

    public double calculate(LocalDate dueDate, LocalDate returnDate) {
        if (!returnDate.isAfter(dueDate)) {
            return 0.0;
        }
        long daysLate = ChronoUnit.DAYS.between(dueDate, returnDate);
        return daysLate * FINE_PER_DAY;
    }
}
