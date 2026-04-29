package com.expenser.model;

public class ExpenserService {

    private Expense[] expenses = new Expense[100];
    private int count = 0;

    public void addExpense(String description, double amount, String category) {

        if (count >= expenses.length) {
            System.out.println("Expense limit reached. Cannot add more.");
            return;
        }

        expenses[count] = new Expense(description, amount, category);
        count++;
        System.out.println("Expense added successfully.");
    }

    public void viewAllExpenses() {

        if (count == 0) {
            System.out.println("No expenses recorded.");
            return;
        }

        System.out.println("All Expenses:");
        for (int i = 0; i < count; i++) {
            System.out.println(expenses[i]);
        }
    }

    public void viewExpensesByCategory(String category) {

        boolean found = false;

        for (int i = 0; i < count; i++) {
            if (expenses[i].getCategory().equalsIgnoreCase(category)) {

                if (!found) {
                    System.out.println("Expenses in category '" + category + "':");
                    found = true;
                }

                System.out.println(expenses[i]);
            }
        }

        if (!found) {
            System.out.println("No expenses found in this category.");
        }
    }

    public double calculateTotalExpenses() {

        double total = 0;

        for (int i = 0; i < count; i++) {
            total += expenses[i].getAmount();
        }

        return total;
    }

    public int getCount() {
        return count;
    }
}