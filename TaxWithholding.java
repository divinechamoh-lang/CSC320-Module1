

/**
 * TaxWithholding.java
 * 
 * Program: Weekly Average Tax Withholding Calculator
 * Course:  CSC320 - Module 3 Critical Thinking
 * 
 * Description:
 *   This program calculates the weekly average tax withholding for a customer
 *   based on their weekly income. The user enters multiple weekly income values,
 *   and the program computes the tax withheld for each week using the following
 *   tiered tax-rate schedule:
 *
 *     Income < $500                       : 10% tax rate
 *     $500  <= Income < $1,500            : 15% tax rate
 *     $1,500 <= Income < $2,500           : 20% tax rate
 *     Income >= $2,500                    : 30% tax rate
 *
 *   After all weeks have been entered, the program displays:
 *     - Each week's income and corresponding tax withheld
 *     - The total tax withheld across all weeks
 *     - The average weekly tax withheld
 */

import java.util.ArrayList;
import java.util.Scanner;

public class TaxWithholding {
    // ----------------------------------------------------------------
    // Constants – tax bracket thresholds and rates
    // ----------------------------------------------------------------
    private static final double BRACKET_LOW    = 500.0;
    private static final double BRACKET_MID    = 1500.0;
    private static final double BRACKET_HIGH   = 2500.0;

    private static final double RATE_10        = 0.10;
    private static final double RATE_15        = 0.15;
    private static final double RATE_20        = 0.20;
    private static final double RATE_30        = 0.30;

    // ----------------------------------------------------------------
    // calculateTax
    //   Returns the tax withheld for a single week's income.
    //   Uses compound relational operators to evaluate each bracket.
    // ----------------------------------------------------------------
    public static double calculateTax(double weeklyIncome) {
        double taxRate;

        if (weeklyIncome < BRACKET_LOW) {
            taxRate = RATE_10;
        } else if (weeklyIncome >= BRACKET_LOW && weeklyIncome < BRACKET_MID) {
            taxRate = RATE_15;
        } else if (weeklyIncome >= BRACKET_MID && weeklyIncome < BRACKET_HIGH) {
            taxRate = RATE_20;
        } else {
            taxRate = RATE_30;
        }

        return weeklyIncome * taxRate;
    }

    // ----------------------------------------------------------------
    // main – entry point
    // ----------------------------------------------------------------
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayList<Double> weeklyIncomes = new ArrayList<>();
        ArrayList<Double> weeklyTaxes  = new ArrayList<>();

        System.out.println("==============================================");
        System.out.println("  Weekly Tax Withholding Calculator");
        System.out.println("==============================================");
        System.out.println("Tax Bracket Schedule:");
        System.out.println("  Income < $500              : 10%");
        System.out.println("  $500  <= Income < $1,500   : 15%");
        System.out.println("  $1,500 <= Income < $2,500  : 20%");
        System.out.println("  Income >= $2,500            : 30%");
        System.out.println("----------------------------------------------");
        System.out.print("How many weeks of income will you enter? ");

        int numWeeks = 0;

        // Validate that the user enters a positive integer for the number of weeks
        while (true) {
            if (scanner.hasNextInt()) {
                numWeeks = scanner.nextInt();
                if (numWeeks > 0) {
                    break;
                } else {
                    System.out.print("Please enter a positive number of weeks: ");
                }
            } else {
                System.out.print("Invalid input. Enter a whole number of weeks: ");
                scanner.next(); // discard invalid token
            }
        }

        System.out.println();

        // Collect weekly income values from the user
        for (int week = 1; week <= numWeeks; week++) {
            double income = 0.0;

            System.out.printf("Enter income for Week %d: $", week);

            // Validate that income is a non-negative number
            while (true) {
                if (scanner.hasNextDouble()) {
                    income = scanner.nextDouble();
                    if (income >= 0) {
                        break;
                    } else {
                        System.out.printf("Income cannot be negative. Re-enter Week %d income: $", week);
                    }
                } else {
                    System.out.printf("Invalid input. Re-enter Week %d income: $", week);
                    scanner.next(); // discard invalid token
                }
            }

            double tax = calculateTax(income);
            weeklyIncomes.add(income);
            weeklyTaxes.add(tax);
        }

        // ---- Compute totals and average ----
        double totalIncome = 0.0;
        double totalTax    = 0.0;

        for (int i = 0; i < numWeeks; i++) {
            totalIncome += weeklyIncomes.get(i);
            totalTax    += weeklyTaxes.get(i);
        }

        double averageWeeklyTax = totalTax / numWeeks;

        // ---- Display results ----
        System.out.println();
        System.out.println("==============================================");
        System.out.println("              RESULTS SUMMARY");
        System.out.println("==============================================");
        System.out.printf("%-8s %-15s %-15s%n", "Week", "Income", "Tax Withheld");
        System.out.println("----------------------------------------------");

        for (int i = 0; i < numWeeks; i++) {
            System.out.printf("%-8d $%-14.2f $%-14.2f%n",
                    (i + 1),
                    weeklyIncomes.get(i),
                    weeklyTaxes.get(i));
        }

        System.out.println("----------------------------------------------");
        System.out.printf("%-8s $%-14.2f $%-14.2f%n", "TOTAL", totalIncome, totalTax);
        System.out.println("----------------------------------------------");
        System.out.printf("Average Weekly Tax Withheld: $%.2f%n", averageWeeklyTax);
        System.out.println("==============================================");

        scanner.close();
    }
}