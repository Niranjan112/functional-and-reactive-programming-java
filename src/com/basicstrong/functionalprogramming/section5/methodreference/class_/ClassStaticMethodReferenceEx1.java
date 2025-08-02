package com.basicstrong.functionalprogramming.section5.methodreference.class_;

import java.util.function.Supplier;

public class ClassStaticMethodReferenceEx1 {

  public static void main(String[] args) {

    /*
     * Example of Class, and it's static Method Reference
     * Here, method reference to a static method of a Class.
     * Format of Object Method Reference: className::staticMethodName
     * If the method signature matches the functional interface, then we can use method reference.
     * In below example, randomDoubleSupplier accepts no argument but return type is double.
     * So, Math.random() also doesn't accept an argument and returns double.
     * So we can use method reference here.
     * */

    Supplier<String> createNewStringSupplier = () -> "Hello, Supplier!";

    System.out.println(createNewStringSupplier.get());

    Supplier<Double> randomDoubleSupplier = Math::random;

    System.out.println("Random Double:" + randomDoubleSupplier.get());
  }

}
