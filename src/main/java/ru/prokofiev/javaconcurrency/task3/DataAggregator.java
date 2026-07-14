package ru.prokofiev.javaconcurrency.task3;

import java.util.concurrent.CompletableFuture;


public class DataAggregator {

    public ProductInfo aggregateProductInfo(
            String productName
    ) {

        CompletableFuture<Double> priceFuture =
                CompletableFuture
                        .supplyAsync(
                                () -> fetchPrice(productName)
                        )
                        .exceptionally(
                                e -> 0.0
                        );

        CompletableFuture<String> descriptionFuture =
                CompletableFuture
                        .supplyAsync(
                                () -> fetchDescription(productName)
                        )
                        .exceptionally(
                                e -> "Нет данных"
                        );

        CompletableFuture<Double> ratingFuture =
                CompletableFuture
                        .supplyAsync(
                                () -> fetchRating(productName)
                        )
                        .exceptionally(
                                e -> 0.0
                        );

        return new ProductInfo(
                productName,
                priceFuture.join(),
                descriptionFuture.join(),
                ratingFuture.join()
        );

    }

    private double fetchPrice(String name){

        delay();

        if(Math.random() < 0.2)
            throw new RuntimeException();

        return 899.99;

    }
    private String fetchDescription(String name){

        delay();

        if(Math.random() < 0.2)
            throw new RuntimeException();

        return "Игровой ноутбук";

    }

    private double fetchRating(String name){

        delay();

        if(Math.random() < 0.2)
            throw new RuntimeException();

        return 4.7;

    }

    private void delay(){

        try {

            Thread.sleep(1000 + (long)(Math.random()*2000));

        } catch (InterruptedException e){

            Thread.currentThread()
                    .interrupt();

        }

    }

}