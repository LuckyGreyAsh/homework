package ru.prokofiev.javaconcurrency.task2;

public class ConcurrentBankExample {

    public static void main(String[] args) {

        ConcurrentBank bank = new ConcurrentBank();

        BankAccount account1 = bank.createAccount(1000);
        BankAccount account2 = bank.createAccount(500);

        System.out.println("До переводов:");
        bank.printAccounts();

        Thread transferThread1 =
                new Thread(() -> {

                    bank.transfer(
                            account1,
                            account2,
                            200
                    );

                    System.out.println("Поток 1 завершил перевод");

                });

        Thread transferThread2 =
                new Thread(() -> {

                    bank.transfer(
                            account2,
                            account1,
                            100
                    );

                    System.out.println("Поток 2 завершил перевод");

                });

        transferThread1.start();
        transferThread2.start();

        try {

            transferThread1.join();
            transferThread2.join();

        } catch (InterruptedException e) {

            e.printStackTrace();

        }

        System.out.println();
        System.out.println("После переводов:");

        bank.printAccounts();

        System.out.println();

        System.out.println("Total balance: " + bank.getTotalBalance()
        );

    }

}