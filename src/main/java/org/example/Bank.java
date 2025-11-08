package org.example;

import java.util.HashMap;
import java.util.Map;

public class Bank {
    private final Map<Integer, BankAccount> accounts = new HashMap<>();
    private int nextAccountNumber = 1010;

    public BankAccount createAccount(double initialBalance) {
        BankAccount account = new BankAccount(nextAccountNumber++, initialBalance);
        accounts.put(account.getAccountNumber(), account);
        System.out.printf("Created account %d with $%.2f%n", account.getAccountNumber(), initialBalance);
        return account;
    }
    public BankAccount getAccount(int accountNumber) {
        return accounts.get(accountNumber);
    }

    public void printAllBalances(){
        System.out.println("\n ********** BANK SUMMARY **********");
        accounts.forEach((num, acc) ->
                System.out.printf("Account %d: $%.2f%n", num, acc.getBalance()));
        System.out.println("*********************\n");
    }
}
