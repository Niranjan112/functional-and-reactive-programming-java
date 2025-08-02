package com.basicstrong.functionalprogramming.section2;

/*
* Lambda function only works with functional interfaces.
*
* */

/*
* Annotation @FunctionalInterface is used to indicate that the interface is intended to be a functional interface.
* If we don't use this annotation, the compiler will not enforce the rules of a functional interface i.e two abstract method can exists.
* If we use this annotation and the interface is not a functional interface, the compiler will throw an error.
*
* It is required in Functional Interface to have exactly one abstract method.
* So that it can execute as lambda function without any ambiguity.
* */

@FunctionalInterface
public interface MyFunctionalInterface {
    // Abstract method
    public void myMethod();
}
