package com.expense;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ExpenseService service = new ExpenseService();

        while (true) {
            System.out.println("\n--- Expense Tracker ---");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Total Expense");
            System.out.println("4. Exit");

            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            if (choice == 1) {
                System.out.print("Enter expense title: ");
                String title = sc.nextLine();

                System.out.print("Enter amount: ");
                double amount = sc.nextDouble();

                Expense e = new Expense(title, amount);
                service.addExpense(e);

            } else if (choice == 2) {
                service.viewExpenses();

            } else if (choice == 3) {
                service.totalExpense();

            } else {
                System.out.println("Thank you for using Expense Tracker!");
                break;
            }
        }
    }
}
