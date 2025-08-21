package com.codesentinel.bankaccount;

public class BankAccount {
    private String accountHolder;
    private double balance;

    public BankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public void setAccountHolder(String accountHolder) {
        this.accountHolder = accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println(amount + " deposited. New balance: " + "<="+ balance+ "=>");
        } else {
            System.out.println("Deposit amount must be positive!");
        }
    }

    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient balance! Withdrawal failed.");
        } else if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive!");
        } else {
            balance -= amount;
            System.out.println(amount + " withdrawn. New balance: " +"<="+ balance+ "=>");
        }
        System.out.println("<=------------------------------------=>");

    }

    public void checkBalance() {
        System.out.println("Current balance: " + "<="+ balance+ "=>");
    }
}
