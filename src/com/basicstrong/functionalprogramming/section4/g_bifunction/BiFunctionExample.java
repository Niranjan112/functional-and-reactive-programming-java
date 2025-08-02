package com.basicstrong.functionalprogramming.section4.g_bifunction;

import java.util.function.BiFunction;

public class BiFunctionExample {

    public static void main(String[] args) {

        /*
        * BiFunction is a functional interface that takes two arguments and produces a result.
        * Input arguments can be of different types or same types, and the result can also be of a different type or same type.
        * */

        BiFunction<String, String, Integer> lengthOfFullName = (firstName, lastName) -> (firstName + lastName).length();

        System.out.println("Length of Full Name: " + lengthOfFullName.apply("John", "Doe"));
    }
}
