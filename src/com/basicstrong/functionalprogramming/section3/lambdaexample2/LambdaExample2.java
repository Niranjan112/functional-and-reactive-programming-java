package com.basicstrong.functionalprogramming.section3.lambdaexample2;

public class LambdaExample2 {
    public static void main(String[] args) {

        // Method with parameter and no return type
        // Type of parameters a and b can be identified by the compiler using type inference

        MathOperation addition = ( a, b) -> System.out.println("Addition: " + (a + b));
        addition.operation(10, 20);

        MathOperation multiplication = ( a, b) -> System.out.println("Multiplication: " + (a * b));
        multiplication.operation(10, 20);
    }
}
