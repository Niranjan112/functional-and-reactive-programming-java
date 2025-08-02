package com.basicstrong.functionalprogramming.section4.a_generic;

public class FunctionalGenericsDemo {

    public static void main(String[] args) {

        // We can pass type as parameter to the functional interface using generics.

        // Here, we are passing String as input and String as output.
        FunctionalGenerics<String, String> fun = str -> str.substring(0, 3);

        String result = fun.execute("Hello, World!");
        System.out.println("Result: " + result); // Output: Result: Hel


        // Here, we are passing String as input and Integer as output.
        FunctionalGenerics<String, Integer> fun1 = str -> str.length();

        Integer result1 = fun1.execute("Hello, World!");
        System.out.println("Length: " + result1); // Output: Length: 13;
    }
}
