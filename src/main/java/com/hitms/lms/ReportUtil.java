package com.hitms.lms;

/**
 * Provides utility methods for calculating and displaying reports.
 */
public class ReportUtil {

    /**
     * Calculates the average of the given scores.
     *
     * @param scores array containing the scores
     * @return average score, or zero if the array is empty
     */
    public static double calculateAverage(int[] scores) {
        if (scores.length == 0) {
            return 0;
        }

        int total = 0;
        for (int score : scores) {
            total += score;
        }
        return (double) total / scores.length;
    }

    /**
     * Prints a report containing the average score.
     *
     * @param scores array containing the scores
     */
    public static void printReport(int[] scores) {
        System.out.println("Average: " + calculateAverage(scores));
    }

    /**
     * Runs a sample report using predefined scores.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        int[] scores = {78, 92, 55, 88};
        printReport(scores);
    }
}