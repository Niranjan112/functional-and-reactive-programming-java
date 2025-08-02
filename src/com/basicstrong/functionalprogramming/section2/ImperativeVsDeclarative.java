package com.basicstrong.functionalprogramming.section2;

import java.util.stream.IntStream;

public class ImperativeVsDeclarative {
    public static void main(String[] args) {
        /*
        * Imperative is hard in reading.
        * It is not thread safe in multi processor environment.
        * As we are mutating and sharing the variable sumOfEvensNum1 in the loop.
        * */

        // Imperative approach
        int sumOfEvensNum1 = 0;
        for (int i = 0; i <= 100; i++) {
            if (i % 2 == 0) {
                sumOfEvensNum1 += i;
            }
        }
        System.out.println("Sum of even numbers from 0 to 100 using imperative approach: " + sumOfEvensNum1);

        /*
        * Declarative is easy in reading.
        * It is thread safe in multi processor environment.
        * */

        // Declarative approach
        int sumOfEvensNum2 = IntStream.rangeClosed(0, 100)
                .filter(n -> n % 2 == 0)
                .reduce((x, y) -> x + y)
                .getAsInt();
        System.out.println("Sum of even numbers from 0 to 100 using declarative approach: " + sumOfEvensNum2);
    }
}
