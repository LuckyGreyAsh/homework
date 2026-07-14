package ru.prokofiev.javacore;

public class Main {

    public static void main(String[] args) {

        MyStringBuilder builder = new MyStringBuilder();

        builder.append("Hello");
        System.out.println(builder);

        builder.append(" World");
        System.out.println(builder);

        builder.append(" Java");
        System.out.println(builder);

        builder.delete(0,6);
        System.out.println(builder);

        builder.undo();
        System.out.println(builder);

        builder.undo();
        System.out.println(builder);

        builder.undo();
        System.out.println(builder);



    }
}