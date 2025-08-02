package com.basicstrong.functionalprogramming.section2;

public class FunctionalInterfaceDemo {

    public static void main(String[] args) {
        /*
        * Provided implementation of the abstract method myMethod() in MyFunctionalInterface interface using lambda expression.
        * Assigned function as a variable.
        * */
        MyFunctionalInterface myFunctionalInterface = () -> System.out.println("Hello, World!");
        // Executing above assigned function as it is a implementation of the abstract method myMethod() in MyFunctionalInterface interface.
        myFunctionalInterface.myMethod();

        /*
        * Sending the function as a parameter to another method on the fly.
        * We can send different function body implementations of the same MyFunctionalInterface of myMethod().
        * */
        onTheFly(() -> System.out.println("Execution 1"));
        onTheFly(() -> System.out.println("Execution 2"));
    }

    public static void onTheFly(MyFunctionalInterface myFunctionalInterface) {
        myFunctionalInterface.myMethod();
    }
}
