/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Project1;

/**
 * Expense.java Stores one expense: the date, the category, a short description
 * and the amount. Group CPAN131 - Personal Expense and Budget Tracker
 */
public class Expense {

    // data for one expense
    private String date;
    private String category;
    private String description;
    private double amount;

    // constructor - sets all four values when an expense is made
    public Expense(String date, String category, String description, double amount) {
        this.date = date;
        this.category = category;
        this.description = description;
        this.amount = amount;
    }

    // getters so other classes can read the values
    public String getDate() {
        return date;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public double getAmount() {
        return amount;
    }

    // returns one line of text in a neat format for the screen
    @Override
    public String toString() {
        return date + " | " + category + " | " + description + " | $" + String.format("%.2f", amount);
    }

    // returns one line that is saved in the file (values separated by commas)
    public String toFileLine() {
        return date + "," + category + "," + description + "," + amount;
    }
}
