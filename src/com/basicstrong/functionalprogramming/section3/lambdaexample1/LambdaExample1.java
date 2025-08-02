package com.basicstrong.functionalprogramming.section3.lambdaexample1;

public class LambdaExample1 {

    public static void main(String[] args) {

        // Method with no parameter and no return type
        Name name = () -> System.out.println("My name is John Doe");
        name.myName();
    }
}
