package ru.prokofiev.javaconcurrency.task2;

import java.util.HashMap;
import java.util.Map;


public class ConcurrentBank {

    private final Map<Integer, BankAccount> accounts = new HashMap<>();
    private int id = 1;

    public synchronized BankAccount createAccount(double balance) {

        BankAccount account = new BankAccount(id++, balance);

        accounts.put(
                account.getId(),
                account
        );

        return account;

    }

    public void transfer(
            BankAccount from,
            BankAccount to,
            double amount
    ) {
        BankAccount firstLock;
        BankAccount secondLock;

        if(from.getId() < to.getId()) {

            firstLock = from;
            secondLock = to;

        } else {

            firstLock = to;
            secondLock = from;

        }

        synchronized(firstLock) {

            synchronized(secondLock) {

                from.withdraw(amount);

                to.deposit(amount);

            }

        }

    }

    public synchronized double getTotalBalance() {

        double total = 0;

        for(BankAccount account : accounts.values()) {

            total += account.getBalance();

        }

        return total;

    }

    public void printAccounts() {

        for (BankAccount account : accounts.values()) {

            System.out.println(account);

        }
    }

}