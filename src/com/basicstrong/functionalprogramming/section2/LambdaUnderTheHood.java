package com.basicstrong.functionalprogramming.section2;

public class LambdaUnderTheHood {

    public static void main(String[] args) {
        /*
        * If we create a anonymous class that implements the MyFunctionalInterface interface,
        * then compiler will create a .class file for the anonymous class.
        * For below example, compiler will create a file named LambdaUnderTheHood$1.class and LambdaUnderTheHood$2.class.
        *
        * If we create too many anonymous classes, then compiler will create too many .class files.
        * And this will lead to a lot of memory consumption and bulky jar.
        *
        * Instead of creating anonymous classes, we can use lambda expressions to create the implementation of the functional interface.
        * So there will be no .class file will be created for the lambda expression.
        * */

        // Creating first implementation of MyFunctionalInterface using anonymous class
        MyFunctionalInterface myFunctionalInterface1 = new MyFunctionalInterface() {
            @Override
            public void myMethod() {
                System.out.println("Implementation 1");
            }
        };

        // Creating a second implementation of MyFunctionalInterface using anonymous class
        MyFunctionalInterface myFunctionalInterface2 = new MyFunctionalInterface() {
            @Override
            public void myMethod() {
                System.out.println("Implementation 2");
            }
        };

        myFunctionalInterface1.myMethod();
        myFunctionalInterface2.myMethod();

        // Creating a third implementation of MyFunctionalInterface using lambda expression which works same as above.
        // But it is more readable and less memory consuming.
        // Here dynamic invocation happens at runtime.
        MyFunctionalInterface myFunctionalInterface3 = () -> System.out.println("Light Weight Implementation using Lambda Expression");
        myFunctionalInterface3.myMethod();
    }
}
