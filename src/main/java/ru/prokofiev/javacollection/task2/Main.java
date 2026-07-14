package ru.prokofiev.javacollection.task2;

import java.util.Map;

public class Main {

    public static void main(String[] args) {

        String[] words = {
                "java",
                "spring",
                "java",
                "hibernate",
                "spring",
                "java"
        };

        Map<String, Integer> result =
                CountElements.countElements(words);

        System.out.println(result);


        Integer[] numbers = {
                1,2,3,1,2,1
        };

        Map<Integer,Integer> numbersResult =
                CountElements.countElements(numbers);

        System.out.println(numbersResult);

    }
}