package com.codesentinel.bankaccount;

public class Main {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("CodeSentinel", 100);
        account.checkBalance();
        account.deposit(50);
        account.withdraw(40);
        account.withdraw(200);
        account.checkBalance();
    }
}
