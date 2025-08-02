package com.basicstrong.functionalprogramming.section1.b_inneranonymousclass;

public class InnerAnonymousClassApproach {
    public static void main(String[] args) {

        /*
         * Earlier in traditionalapproach_1,
         * we created a class MyRunnable which implements Runnable interface
         * and overrides run() method
         *
         * Now here we are creating an inner anonymous class of Runnable interface
         * and overriding run() method at the same time.
         *
         * So here there is no need to create a separate class MyRunnable
         */

        // Creating thread and passing MyRunnable object to it as inner anonymous class
        Thread thread = new Thread(new Runnable() {

            @Override
            public void run() {
                System.out.println("Hello from Runnable inner anonymous class - Thread Executed");
            }

        });

        // Starting the thread,
        // This will call override method run() of above inner anonymous Runnable class.
        thread.start();
    }
}
