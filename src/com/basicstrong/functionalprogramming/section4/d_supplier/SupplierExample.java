package com.basicstrong.functionalprogramming.section4.d_supplier;

import java.util.function.Supplier;

public class SupplierExample {

    public static void main(String[] args) {

        /*
        * Supplier is a functional interface that represents a supplier of results.
        * It does not take any input but returns a value.
        * */

        Supplier<String> createNewStringSupplier = () -> "Hello, Supplier!";

        System.out.println(createNewStringSupplier.get());

        Supplier<Double> randomDoubleSupplier = () -> Math.random();

        System.out.println("Random Double:" + randomDoubleSupplier.get());
    }
}
