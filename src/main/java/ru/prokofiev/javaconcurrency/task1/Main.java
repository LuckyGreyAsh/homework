package ru.prokofiev.javaconcurrency.task1;

public class Main {

    public static void main(String[] args) {

        BlockingQueue<Integer> queue = new BlockingQueue<>(2);

        Thread producer = new Thread(() -> {

            try {

                for (int i = 1; i <= 5; i++) {

                    queue.enqueue(i);

                    System.out.println(
                            "Добавили: " + i
                    );

                }

            } catch (InterruptedException e) {

                e.printStackTrace();

            }

        });

        Thread consumer = new Thread(() -> {

            try {

                while(true) {

                    Integer value = queue.dequeue();

                    System.out.println("Получили: " + value);

                    Thread.sleep(3000);

                }

            } catch (InterruptedException e) {

                e.printStackTrace();

            }

        });

        producer.start();
        consumer.start();

    }
}