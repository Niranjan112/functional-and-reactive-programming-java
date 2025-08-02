package com.basicstrong.functionalprogramming.section3.lambdaexample3_4;

public class LambdaExample3 {

    public static void main(String[] args) {

        // Method with parameter and return type

        LengthOfString len = str -> str.length();
        int length = len.length("Hello World");
        System.out.println("Length of the string is: " + length);
    }
}
