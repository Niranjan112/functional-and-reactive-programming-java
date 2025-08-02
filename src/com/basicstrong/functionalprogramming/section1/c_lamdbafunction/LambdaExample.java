package com.basicstrong.functionalprogramming.section1.c_lamdbafunction;

public class LambdaExample {

    public static void main(String[] args) {

        Thread thread = new Thread(() -> System.out.println("Hello from Runnable - Thread Executed"));

        thread.start();
    }
}
