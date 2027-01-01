package com.hitms.lms;

import java.time.LocalDate;
import com.hitms.lms.util.LibraryUtils;

/**
 * Main class demonstrating the library utility methods.
 */
public class Main {

    /**
     * Runs the application and displays formatted title and date difference.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        System.out.println(
            LibraryUtils.formatTitle(" the great gatsby ")
        );

        System.out.println(
            LibraryUtils.daysBetween(
                LocalDate.of(2026, 1, 1),
                LocalDate.of(2026, 1, 15)
            )
        );
    }
}