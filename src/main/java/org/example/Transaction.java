package org.example;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

public class Transaction implements Runnable{
    private final BankAccount fromAccount;
    private final BankAccount toAccount;
    private final double amount;
    private final String transactionName;

    public Transaction(BankAccount fromAccount,
                       BankAccount toAccount,
                       double amount,
                       String transactionName) {
        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
        this.amount = amount;
        this.transactionName = transactionName;
    }

    @Override
    public void run() {
        try {
            System.out.printf("%s started: Transfer $%.2f from from %d → %d%n", transactionName, amount, fromAccount.getAccountNumber(), toAccount.getAccountNumber());

            //For Simulating network or processing delay with the thread
            Random random = ThreadLocalRandom.current();
            Thread.sleep(random.nextLong(1000, 5101));

            fromAccount.withdraw(amount);
            toAccount.deposit(amount);

            System.out.printf("Completed Successfully: %s%n", transactionName);

        }
        catch (InterruptedException e) {
            // THIS IS CRITICAL — restores the interrupted flag!
            Thread.currentThread().interrupt();
            System.out.printf("CANCELLED: %s (interrupted)%n", transactionName);
        }
    }
}
