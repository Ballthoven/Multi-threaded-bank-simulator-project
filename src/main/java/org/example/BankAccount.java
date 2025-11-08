package org.example;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class BankAccount {
    private double balance;
    private final Lock lock = new ReentrantLock();
    private final Condition condition = lock.newCondition();
    private final int accountNumber;
    public BankAccount(int accountNumber, double intialBalance) {
        this.accountNumber = accountNumber;
        this.balance = intialBalance;
    }

    //To deposit Money
    public void deposit(double amount) {
        lock.lock();
        try {
            balance += amount;
            System.out.printf("Deposite $%.2f → Account %d | Balance: $%.2f" , amount, accountNumber, balance);
            condition.signalAll(); // Waiting for withdrawls
        }
        finally {
            lock.unlock();
        }

    }

    //Withraw money (blocks if not enough balance)
    public void withdraw(double amount) throws InterruptedException /*thrown when a thread is interrupted while it is in a waiting, sleeping, or otherwise blocked state*/ {
        lock.lockInterruptibly();
        try {
            while(balance < amount) {
                System.out.printf("Account %d: Insufficient funds for $%.2f (Balance: $%.2f). Waiting...%n", accountNumber, amount, balance);
            condition.await();
            }
            balance -= amount;
            System.out.printf("✓ Withdrew $%.2f ← Account %d | Balance: $%.2f%n",
                    amount, accountNumber, balance);
        }
        finally {
            lock.unlock();
        }
    }

    public double getBalance() {
        lock.lock();
        try {
            return balance;
        }
        finally {
            lock.unlock();
        }
    }
    public int getAccountNumber() {
        return accountNumber;
    }
}
