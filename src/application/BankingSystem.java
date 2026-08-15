package application;

import models.DepositTransaction;
import models.Transaction;
import models.ViewBalanceTransaction;
import models.WithdrawTransaction;

import java.util.ArrayList;
import java.util.Scanner;

public class BankingSystem {
    private final static String divider = "==========================================";
    public static Scanner scanner = new Scanner(System.in);
    public ArrayList<Transaction> transactionHistory;
    public boolean isRunning = false;
    public double balance = 0;

    public BankingSystem() {
        transactionHistory = new ArrayList<>();
        isRunning = true;
    }

    public void selectTransaction() {
        System.out.print("\033[H\033[2J");
        System.out.flush();

        System.out.println(divider);
        System.out.println("Banking System");
        System.out.println(divider);
        for (ValidTransactions t: ValidTransactions.values()) {
            System.out.println(t.toString());
        }
        System.out.println(divider);
        System.out.println("Create a transaction: ");

        String choice = scanner.next().toUpperCase();
        ValidTransactions type;
        Transaction transaction = null;
        int newTransactionIndex = transactionHistory.size() + 1;

        try {
            type = ValidTransactions.valueOf(choice);
        } catch (Exception e) {
            return;
        }

        switch (type) {
            case VIEW -> transaction = new ViewBalanceTransaction(newTransactionIndex);
            case DEPOSIT -> {
                System.out.println("Enter amount to deposit: ");
                transaction = new DepositTransaction(newTransactionIndex, scanner.nextDouble());
            }
            case WITHDRAW -> {
                System.out.println("Enter amount to withdraw: ");
                transaction = new WithdrawTransaction(newTransactionIndex, scanner.nextDouble());
            }
            case EXIT -> stop();
            default -> System.out.println("Error transaction type.");
        }

        if (transaction != null) {
            createTransaction(transaction);
            executeTransaction(transaction);
        }
    }

    private void createTransaction(Transaction transaction)  {
        transactionHistory.add(transaction);
    }

    private void executeTransaction(Transaction transaction)  {
        double amount = transaction.getAmount();

        if (amount < 0) {
            System.out.println("Transaction amount must not be negative.");
            return;
        }

        System.out.println(divider);
        if (transaction instanceof ViewBalanceTransaction) {
            System.out.printf("Current balance: $%.2f\n", balance);
        }  else if (transaction instanceof DepositTransaction) {
            balance += amount;
            System.out.printf("Successfully deposited: $%.2f\n", amount);
        } else if (transaction instanceof WithdrawTransaction
            && amount <= balance) {
            balance -= amount;
            System.out.printf("Successfully withdrew: $%.2f\n", amount);
        } else {
            System.out.println("Transaction invalid");
        }
    }

    private void stop() {
        isRunning = false;
        scanner.close();
    }
}

