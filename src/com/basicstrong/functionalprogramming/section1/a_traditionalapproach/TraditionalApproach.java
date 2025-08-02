package com.basicstrong.functionalprogramming.section1.a_traditionalapproach;

public class TraditionalApproach {
    public static void main(String[] args) {

        // Creating object of our class MyRunnable which implements Runnable class
        MyRunnable runnable = new MyRunnable();

        // Creating thread and passing MyRunnable object to it
        // By passing MyRunnable object to Thread object,
        // we are telling thread to execute run() method of MyRunnable class
        Thread thread = new Thread(runnable);

        // Starting the thread,
        // This will call override method run() of MyRunnable class
        thread.start();
    }
}
