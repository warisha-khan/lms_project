
package com.hitms.lms;

import java.util.HashMap;
import java.util.Map;

/**
 * Provides library catalogue management operations.
 * Allows users to add, issue, and return books.
 */
public class LibraryService {

    private final Map<String, Integer> catalogue = new HashMap<>();

    /**
     * Adds copies of a book to the library catalogue.
     *
     * @param title the title of the book
     * @param copies the number of copies to add
     * @return the total number of copies available after adding
     */
    public int addBook(String title, int copies) {
        catalogue.merge(title, copies, Integer::sum);
        return catalogue.get(title);
    }

    /**
     * Issues one copy of a book from the catalogue.
     *
     * @param title the title of the book to issue
     * @return the number of copies remaining after issuing
     * @throws BookUnavailableException if no copies of the book are available
     */
    public int issueBook(String title)
            throws BookUnavailableException {

        if (catalogue.getOrDefault(title, 0) <= 0) {
            throw new BookUnavailableException(
                "'" + title + "' has no copies available."
            );
        }

        catalogue.merge(title, -1, Integer::sum);
        return catalogue.get(title);
    }

    /**
     * Returns one copy of a book to the library catalogue.
     *
     * @param title the title of the book being returned
     * @return the number of copies available after returning
     */
    public int returnBook(String title) {
        catalogue.merge(title, 1, Integer::sum);
        return catalogue.get(title);
    }
}
