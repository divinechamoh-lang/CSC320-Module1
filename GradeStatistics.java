/**
 * Program:     GradeStatistics.java
 * Description: Reads ten floating-point grades from the user via a for-loop,
 *              then calculates and displays the average, maximum, and minimum.
 *              Input validation prevents non-numeric and out-of-range entries.
 *              A definite for-loop (counter-controlled) prevents an endless loop.
 *
 * Author:  [Student Name]
 * Course:  CSC320 – Programming I
 * Module:  4 – Critical Thinking Assignment
 * Date:    June 2026
 */

import java.util.Scanner;

public class GradeStatistics {

    public static void main(String[] args) {

        // ── Named constants ────────────────────────────────────────────────────
        final int    NUM_GRADES = 10;     // exact number of grades to collect
        final double MIN_VALID  = 0.0;    // lowest acceptable grade
        final double MAX_VALID  = 100.0;  // highest acceptable grade

        // ── Variable declarations ──────────────────────────────────────────────
        Scanner inputScanner = new Scanner(System.in);
        double  gradeSum     = 0.0;
        double  gradeMax     = Double.MIN_VALUE;  // start below any real grade
        double  gradeMin     = Double.MAX_VALUE;  // start above any real grade
        double  currentGrade;

        // ── Program banner ─────────────────────────────────────────────────────
        System.out.println("=========================================");
        System.out.println("       Grade Statistics Calculator       ");
        System.out.println("=========================================");
        System.out.println("Enter " + NUM_GRADES + " grades (each between "
                           + MIN_VALID + " and " + MAX_VALID + "):\n");

        // ── For-loop: counter-controlled, runs exactly NUM_GRADES times ────────
        // Using a definite for-loop with a fixed upper bound (NUM_GRADES)
        // guarantees the loop terminates — preventing an endless loop.
        for (int gradeCount = 1; gradeCount <= NUM_GRADES; gradeCount++) {

            // ── Inner validation loop ──────────────────────────────────────────
            // Keeps prompting until the user enters a valid numeric grade.
            // Calling inputScanner.next() on non-numeric input discards the bad
            // token so the Scanner does not re-read it (key infinite-loop guard).
            boolean inputAccepted = false;

            while (!inputAccepted) {
                System.out.print("  Enter grade " + gradeCount + " of "
                                 + NUM_GRADES + ": ");

                if (inputScanner.hasNextDouble()) {
                    currentGrade = inputScanner.nextDouble();

                    // Compound relational check: grade must be within [MIN, MAX]
                    if (currentGrade >= MIN_VALID && currentGrade <= MAX_VALID) {

                        gradeSum += currentGrade;                     // accumulate

                        if (currentGrade > gradeMax) {                // track max
                            gradeMax = currentGrade;
                        }
                        if (currentGrade < gradeMin) {                // track min
                            gradeMin = currentGrade;
                        }

                        inputAccepted = true;   // valid — exit validation loop

                    } else {
                        System.out.println("    [!] Out of range. "
                            + "Please enter a value between "
                            + MIN_VALID + " and " + MAX_VALID + ".");
                    }

                } else {
                    // Non-numeric token: discard it and re-prompt
                    System.out.println("    [!] Non-numeric input detected. "
                        + "Please enter a number.");
                    inputScanner.next();   // discard bad token — prevents
                }                          // inner loop from spinning forever
            } // end while
        } // end for

        // ── Calculate average ──────────────────────────────────────────────────
        double gradeAverage = gradeSum / NUM_GRADES;

        // ── Display results ────────────────────────────────────────────────────
        System.out.println("\n=========================================");
        System.out.println("               Results                   ");
        System.out.println("=========================================");
        System.out.printf("  Average  :  %.2f%n", gradeAverage);
        System.out.printf("  Maximum  :  %.2f%n", gradeMax);
        System.out.printf("  Minimum  :  %.2f%n", gradeMin);
        System.out.println("=========================================");

        inputScanner.close();
    } // end main
} // end class GradeStatistics



