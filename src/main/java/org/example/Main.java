package org.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("************************");
        System.out.println("Multi-threaded Bank Simulator");
        System.out.println("************************");

        Bank bank = new Bank();

        //To create accounts
        BankAccount Ifechukwu = bank.createAccount(500.00);
        BankAccount Ballthoven = bank.createAccount(200.00);
        BankAccount Fredrick = bank.createAccount(1500.00);

        bank.printAllBalances();

        //Create customers
        Customer customer1 = new Customer("Ifechukwu", bank);
        Customer customer2 = new Customer("Ballthoven", bank);
        Customer customer3 = new Customer("Fredrick", bank);


        // Start upcoming Transfers
        customer1.sendMoney(Ifechukwu, Ballthoven, 180.00, 2);
        customer2.sendMoney(Ballthoven, Fredrick, 100.00, 5);
        customer3.sendMoney(Fredrick, Ifechukwu, 400.00, 3);

        //Let all threads finish
        System.out.println("Running simulation... (15 seconds max)\n");
        long deadline = System.currentTimeMillis() + 15000;

        while (System.currentTimeMillis() < deadline) {
            try {
                Thread.sleep(2000);  // Update every 2 seconds
                bank.printAllBalances();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }

        System.out.println("Simulation Complete!");
        bank.printAllBalances();
    }
}