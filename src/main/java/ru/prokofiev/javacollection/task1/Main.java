package ru.prokofiev.javacollection.task1;

public class Main {

    public static void main(String[] args) {

        String[] words = {
                "java",
                "spring",
                "hibernate"
        };

        String[] upperWords =
                CollectionMapping.arrayMapping(
                        words,
                        word -> word.toUpperCase()
                );

        for (String word : upperWords) {
            System.out.println(word);
        }


        Integer[] numbers = {1, 2, 3, 4};

        Integer[] squared =
                CollectionMapping.arrayMapping(
                        numbers,
                        number -> number * number
                );

        for (Integer number : squared) {
            System.out.println(number);
        }
    }
}