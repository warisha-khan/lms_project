package com.hitms.lms;

/**
 * Demonstrates issuing a book and handling unavailable-book errors.
 */
public class LibraryIssueDemo {

    /**
     * Issues one copy of a book.
     *
     * @param copies number of available copies
     * @param title title of the book
     * @return number of copies remaining
     * @throws BookUnavailableException if no copies are available
     */
    public static int issueBook(int copies, String title)
            throws BookUnavailableException {
        if (copies <= 0) {
            throw new BookUnavailableException(
                "'" + title + "' has no copies available."
            );
        }
        return copies - 1;
    }

    /**
     * Runs the book-issuing demonstration.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        try {
            System.out.println(
                "Remaining copies: " + issueBook(3, "Clean Code")
            );
            System.out.println(issueBook(0, "Clean Code"));
        } catch (BookUnavailableException e) {
            System.out.println("Transaction failed: " + e.getMessage());
        }
    }
}