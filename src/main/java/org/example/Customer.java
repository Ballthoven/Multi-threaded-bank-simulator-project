package org.example;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

public class Customer {
    private final String kamsi;
    private final Bank bank;

    public Customer(String kamsi, Bank bank) {
        this.kamsi = kamsi;
        this.bank = bank;
    }

    public void sendMoney(BankAccount from, BankAccount to, double amount, int times) {
        for (int i = 1; i <= times ; i++) {
            String Kamsi = kamsi + "'s Transfer #" + i;
            Transaction transaction = new Transaction(from, to, amount, Kamsi);
            new Thread(transaction).start();

            //Delay between customer's transactions
            try {
                Random random = ThreadLocalRandom.current();
                Thread.sleep(random.nextLong(1000, 5101));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }


}
