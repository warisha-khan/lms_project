
package com.hitms.lms;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FineCalculatorTest {

    @Test
    void noFineWithinGracePeriod() {
        FineCalculator calculator = new FineCalculator();

        assertEquals(0.0, calculator.calculateFine(5));
    }

    @Test
    void calculatesFineAfterGracePeriod() {
        FineCalculator calculator = new FineCalculator();

        assertEquals(2.5, calculator.calculateFine(10));
    }

    @Test
    void fineDoesNotExceedMaximum() {
        FineCalculator calculator = new FineCalculator();

        assertEquals(20.0, calculator.calculateFine(100));
    }

    @Test
    void noFineForZeroOverdueDays() {
        FineCalculator calculator = new FineCalculator();

        assertEquals(0.0, calculator.calculateFine(0));
    }
}
