
package com.hitms.lms;

/**
 * Exception thrown when a requested book is not available
 * in the library catalogue.
 */
public class BookUnavailableException extends Exception {

    /**
     * Creates an exception with the specified error message.
     *
     * @param message explanation of why the book is unavailable
     */
    public BookUnavailableException(String message) {
        super(message);
    }
}
