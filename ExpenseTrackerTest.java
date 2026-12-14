/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Project1;

/**
 * ExpenseTrackerTest.java Simple test cases for the Expense Tracker. Run it and
 * check that every test says PASS. Group CPAN131
 */
import java.util.ArrayList;

public class ExpenseTrackerTest {

    // counts how many tests passed and failed
    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        System.out.println("Running tests...\n");

        testExpenseGetters();
        testExpenseToString();
        testCalculateTotalEmptyList();
        testCalculateTotalWithItems();
        testCategoryTotal();
        testCategoryIgnoresCase();
        testParseGoodLine();
        testParseBadLine();

        System.out.println("\nPassed: " + passed + "   Failed: " + failed);
    }

    // checks a condition and prints PASS or FAIL
    public static void check(String testName, boolean condition) {
        if (condition) {
            System.out.println("PASS - " + testName);
            passed++;
        } else {
            System.out.println("FAIL - " + testName);
            failed++;
        }
    }

    public static void testExpenseGetters() {
        Expense e = new Expense("2026-12-04", "Food", "Pizza", 12.5);
        check("Expense getters return the right values",
                e.getCategory().equals("Food") && e.getAmount() == 12.5);
    }

    public static void testExpenseToString() {
        Expense e = new Expense("2026-12-04", "Food", "Pizza", 12.5);
        check("Expense toString shows the amount with 2 decimals",
                e.toString().endsWith("$12.50"));
    }

    public static void testCalculateTotalEmptyList() {
        ArrayList<Expense> list = new ArrayList<Expense>();
        check("Total of an empty list is 0",
                ExpenseTracker.calculateTotal(list) == 0);
    }

    public static void testCalculateTotalWithItems() {
        ArrayList<Expense> list = new ArrayList<Expense>();
        list.add(new Expense("2026-12-01", "Food", "Lunch", 10.0));
        list.add(new Expense("2026-12-02", "Rent", "December rent", 900.0));
        list.add(new Expense("2026-12-03", "Fun", "Movie", 15.5));
        check("Total of three expenses is 925.5",
                ExpenseTracker.calculateTotal(list) == 925.5);
    }

    public static void testCategoryTotal() {
        ArrayList<Expense> list = new ArrayList<Expense>();
        list.add(new Expense("2026-12-01", "Food", "Lunch", 10.0));
        list.add(new Expense("2026-12-02", "Food", "Dinner", 20.0));
        list.add(new Expense("2026-12-03", "Fun", "Movie", 15.0));
        check("Food category total is 30",
                ExpenseTracker.calculateCategoryTotal(list, "Food") == 30.0);
    }

    public static void testCategoryIgnoresCase() {
        ArrayList<Expense> list = new ArrayList<Expense>();
        list.add(new Expense("2026-12-01", "Food", "Lunch", 10.0));
        check("Category search ignores upper and lower case",
                ExpenseTracker.calculateCategoryTotal(list, "FOOD") == 10.0);
    }

    public static void testParseGoodLine() {
        Expense e = ExpenseTracker.parseLine("2026-12-04,Transport,Bus pass,45.0");
        check("parseLine reads a good line from the file",
                e != null && e.getDescription().equals("Bus pass") && e.getAmount() == 45.0);
    }

    public static void testParseBadLine() {
        Expense e = ExpenseTracker.parseLine("this is not valid");
        check("parseLine returns null for a bad line", e == null);
    }
}
