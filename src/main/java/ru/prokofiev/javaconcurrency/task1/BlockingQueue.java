package ru.prokofiev.javaconcurrency.task1;

import java.util.LinkedList;
import java.util.Queue;

public class BlockingQueue<T> {

    private final Queue<T> queue;
    private final int capacity;
    public BlockingQueue(int capacity) {

        this.capacity = capacity;
        this.queue = new LinkedList<>();

    }

    public synchronized void enqueue(T element) throws InterruptedException {

        while (queue.size() == capacity) {

            System.out.println("Очередь заполнена");
            System.out.println("producer ждёт");

            wait();

            System.out.println("producer продолжает");

        }

        queue.add(element);

        notifyAll();

    }

    public synchronized T dequeue() throws InterruptedException {

        while (queue.isEmpty()) {

            System.out.println("Очередь пустая");
            System.out.println("consumer ждёт");

            wait();

            System.out.println("consumer продолжает");

        }

        T element = queue.poll();

        notifyAll();

        return element;

    }

    public synchronized int size() {

        return queue.size();

    }
}