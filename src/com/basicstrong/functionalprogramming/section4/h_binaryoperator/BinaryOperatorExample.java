package com.basicstrong.functionalprogramming.section4.h_binaryoperator;

import java.util.function.BinaryOperator;

public class BinaryOperatorExample {

    public static void main(String[] args) {

        /*
        * BinaryOperator is a functional interface that takes two arguments of the same type and returns a result of the same type.
        * BinaryOperator extends BiFunction.
        *
        * Below is an example of sending two parameter input as strings and returning a string as output.
        * */

        BinaryOperator<String> printFullName = (firstName, lastName) -> firstName + " " + lastName;

        String fullName = printFullName.apply("Niranjan", "Sharma");

        System.out.println("Full Name: " + fullName);
    }
}
