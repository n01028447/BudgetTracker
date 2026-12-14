/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Project1;

/**
 * ExpenseTracker.java Menu-driven Personal Expense and Budget Tracker. The user
 * can add expenses, view them, see totals by category, set a monthly budget,
 * and save or load expenses from a file. Group CPAN131
 */
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class ExpenseTracker {

    // name of the file used to save expenses
    private static final String FILE_NAME = "expenses.txt";

    // list that holds all the expenses
    private static ArrayList<Expense> expenses = new ArrayList<Expense>();

    // the monthly budget (0 means no budget set yet)
    private static double monthlyBudget = 0;

    // ---------- MAIN PROGRAM ----------
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean running = true;

        System.out.println("Welcome to the Personal Expense and Budget Tracker!");

        // keep showing the menu until the user chooses to exit
        while (running) {
            showMenu();
            int choice = readInt(input, "Enter your choice: ");

            if (choice == 1) {
                addExpense(input);
            } else if (choice == 2) {
                viewAllExpenses();
            } else if (choice == 3) {
                viewCategoryTotals();
            } else if (choice == 4) {
                setBudget(input);
            } else if (choice == 5) {
                checkBudget();
            } else if (choice == 6) {
                saveExpensesToFile();
            } else if (choice == 7) {
                loadExpensesFromFile();
            } else if (choice == 0) {
                running = false;
                System.out.println("Goodbye! Your money is in good hands.");
            } else {
                System.out.println("Please pick a number from the menu.");
            }
        }

        input.close();
    }

    // prints the menu options
    public static void showMenu() {
        System.out.println();
        System.out.println("========== MENU ==========");
        System.out.println("1. Add an expense");
        System.out.println("2. View all expenses");
        System.out.println("3. View totals by category");
        System.out.println("4. Set monthly budget");
        System.out.println("5. Check budget");
        System.out.println("6. Save expenses to file");
        System.out.println("7. Load expenses from file");
        System.out.println("0. Exit");
        System.out.println("==========================");
    }

    // ---------- MENU OPTION 1: ADD AN EXPENSE (Manash) ----------
    public static void addExpense(Scanner input) {
        System.out.println("\n-- Add a new expense --");
        String date = readText(input, "Date (for example 2026-12-04): ");
        String category = readText(input, "Category (Food, Rent, Transport, Fun, Other): ");
        String description = readText(input, "Short description: ");
        double amount = readPositiveAmount(input, "Amount: $");

        Expense newExpense = new Expense(date, category, description, amount);
        expenses.add(newExpense);
        System.out.println("Expense saved to the list.");
    }

    // ---------- MENU OPTION 2: VIEW ALL EXPENSES ----------
    public static void viewAllExpenses() {
        System.out.println("\n-- All expenses --");
        if (expenses.size() == 0) {
            System.out.println("No expenses yet.");
            return;
        }

        for (int i = 0; i < expenses.size(); i++) {
            System.out.println((i + 1) + ". " + expenses.get(i));
        }
        System.out.println("Total spent: $" + String.format("%.2f", calculateTotal(expenses)));
    }

    // ---------- MENU OPTION 3: TOTALS BY CATEGORY ----------
    public static void viewCategoryTotals() {
        System.out.println("\n-- Totals by category --");
        String[] categories = {"Food", "Rent", "Transport", "Fun", "Other"};

        for (String category : categories) {
            double total = calculateCategoryTotal(expenses, category);
            System.out.println(category + ": $" + String.format("%.2f", total));
        }
    }

    // ---------- MENU OPTION 4: SET MONTHLY BUDGET ----------
    public static void setBudget(Scanner input) {
        System.out.println("\n-- Set monthly budget --");
        monthlyBudget = readPositiveAmount(input, "Monthly budget: $");
        System.out.println("Budget set to $" + String.format("%.2f", monthlyBudget));
    }

    // ---------- MENU OPTION 5: CHECK BUDGET ----------
    public static void checkBudget() {
        System.out.println("\n-- Budget check --");
        if (monthlyBudget == 0) {
            System.out.println("No budget set yet. Use option 4 first.");
            return;
        }

        double spent = calculateTotal(expenses);
        double remaining = monthlyBudget - spent;
        System.out.println("Budget:    $" + String.format("%.2f", monthlyBudget));
        System.out.println("Spent:     $" + String.format("%.2f", spent));

        if (remaining >= 0) {
            System.out.println("Remaining: $" + String.format("%.2f", remaining));
        } else {
            System.out.println("You are over budget by $" + String.format("%.2f", -remaining) + "!");
        }
    }

    // ---------- MENU OPTION 6: SAVE TO FILE ----------
    public static void saveExpensesToFile() {
        try {
            PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME));
            for (Expense e : expenses) {
                writer.println(e.toFileLine());
            }
            writer.close();
            System.out.println("Expenses saved to " + FILE_NAME);
        } catch (IOException error) {
            System.out.println("Could not save the file: " + error.getMessage());
        }
    }

    // ---------- MENU OPTION 7: LOAD FROM FILE ----------
    public static void loadExpensesFromFile() {
        try {
            BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME));
            expenses.clear();
            String line = reader.readLine();

            while (line != null) {
                Expense loaded = parseLine(line);
                if (loaded != null) {
                    expenses.add(loaded);
                }
                line = reader.readLine();
            }
            reader.close();
            System.out.println("Loaded " + expenses.size() + " expenses from " + FILE_NAME);
        } catch (IOException error) {
            System.out.println("Could not load the file. Save some expenses first.");
        }
    }

    // turns one line from the file back into an Expense (returns null if the line is bad)
    public static Expense parseLine(String line) {
        String[] parts = line.split(",");
        if (parts.length != 4) {
            return null;
        }
        try {
            double amount = Double.parseDouble(parts[3]);
            return new Expense(parts[0], parts[1], parts[2], amount);
        } catch (NumberFormatException error) {
            return null;
        }
    }

    // ---------- CALCULATION HELPERS (used by the menu and by the tests) ----------
    // adds up the amounts of every expense in the list
    public static double calculateTotal(ArrayList<Expense> list) {
        double total = 0;
        for (Expense e : list) {
            total = total + e.getAmount();
        }
        return total;
    }

    // adds up the amounts for one category only
    public static double calculateCategoryTotal(ArrayList<Expense> list, String category) {
        double total = 0;
        for (Expense e : list) {
            if (e.getCategory().equalsIgnoreCase(category)) {
                total = total + e.getAmount();
            }
        }
        return total;
    }

    // ---------- INPUT HELPERS (used so the same code is not written many times) ----------
    // reads a whole line of text and makes sure it is not empty
    public static String readText(Scanner input, String message) {
        System.out.print(message);
        String text = input.nextLine().trim();
        while (text.isEmpty()) {
            System.out.print("This cannot be empty. Try again: ");
            text = input.nextLine().trim();
        }
        return text;
    }

    // reads a whole number and keeps asking until it is a valid number
    public static int readInt(Scanner input, String message) {
        System.out.print(message);
        while (!input.hasNextInt()) {
            input.next();
            System.out.print("Please type a whole number: ");
        }
        int number = input.nextInt();
        input.nextLine(); // clear the rest of the line
        return number;
    }

    // reads an amount of money that must be bigger than zero
    public static double readPositiveAmount(Scanner input, String message) {
        double amount = -1;
        while (amount <= 0) {
            System.out.print(message);
            if (input.hasNextDouble()) {
                amount = input.nextDouble();
            } else {
                input.next();
            }
            input.nextLine(); // clear the rest of the line
            if (amount <= 0) {
                System.out.println("Amount must be a number bigger than 0.");
            }
        }
        return amount;
    }
}
