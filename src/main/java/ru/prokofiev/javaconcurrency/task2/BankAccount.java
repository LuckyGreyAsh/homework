package ru.prokofiev.javaconcurrency.task2;

public class BankAccount {

    private final int id;
    private double balance;

    public BankAccount(int id, double balance) {
        this.id = id;
        this.balance = balance;
    }

    public synchronized void deposit(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException("Сумма пополнения должна быть больше 0");
        }

        balance += amount;
    }

    public synchronized void withdraw(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException("Сумма снятия должна быть больше 0");
        }

        if (balance < amount) {
            throw new RuntimeException("Недостаточно средств");
        }

        balance -= amount;
    }

    public synchronized double getBalance() {

        return balance;

    }

    public int getId() {

        return id;

    }

    @Override
    public String toString() {

        return "Account{" +
                "id=" + id +
                ", balance=" + balance +
                '}';

    }
}