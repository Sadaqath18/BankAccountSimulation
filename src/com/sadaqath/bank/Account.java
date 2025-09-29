package com.sadaqath.bank;

import java.util.ArrayList;
import java.util.List;

public class Account {
    private String name;
    private int accountNumber;
    private double balance;
    private List<String> transactionHistory;

    public Account(String name, int accountNumber) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.balance = 0;
        this.transactionHistory = new ArrayList<>();
    }

    public void deposit(double amount) {
        if(amount > 0) {
            balance += amount;
            transactionHistory.add("Deposited: " + amount);
            System.out.println("✅ Amount deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    public void withdraw(double amount) {
        if(amount > 0 && amount <= balance) {
            balance -= amount;
            transactionHistory.add("Withdrawn: " + amount);
            System.out.println("✅ Amount withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance or invalid amount!");
        }
    }

    public void showBalance() {
        System.out.println("💰 Current Balance: " + balance);
    }

    public void showTransactions() {
        System.out.println("📜 Transaction History:");
        if(transactionHistory.isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            for(String t : transactionHistory) {
                System.out.println(t);
            }
        }
    }
}
