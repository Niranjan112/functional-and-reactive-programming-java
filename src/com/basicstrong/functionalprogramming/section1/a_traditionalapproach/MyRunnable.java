package com.basicstrong.functionalprogramming.section1.a_traditionalapproach;

public class MyRunnable implements Runnable {

    @Override
    public void run() {
        System.out.println("Hello from MyRunnable - Thread Executed");
    }
}
