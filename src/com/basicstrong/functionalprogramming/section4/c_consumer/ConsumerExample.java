package com.basicstrong.functionalprogramming.section4.c_consumer;

import java.util.List;
import java.util.function.Consumer;

public class ConsumerExample {

    public static void main(String[] args) {

        /*
        * Consumer is a functional interface that represents an operation that takes a single input argument and returns no result.
        * It is often used to perform operations on objects without returning any value.
        * */

        List<Integer> integerList = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        Consumer<Integer> printNumbersConsumer = num -> System.out.println(num);

        print(integerList, printNumbersConsumer);

    }

    private static <T> void print(List<T> list, Consumer<T> consumer) {
        for(T item: list) {
            consumer.accept(item);
        }
    }
}
