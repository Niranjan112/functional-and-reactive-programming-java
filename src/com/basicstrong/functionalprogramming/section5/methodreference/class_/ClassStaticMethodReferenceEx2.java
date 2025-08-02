package com.basicstrong.functionalprogramming.section5.methodreference.class_;

import java.util.function.BiFunction;

public class ClassStaticMethodReferenceEx2 {

  public static void main(String[] args) {

    // In ClassStaticMethodReferenceEx1, we referenced Math::random that accept no argument.
    // Here, we are referencing A_Class::staticMethod that accepts two String arguments and returns a String.

    BiFunction<String, String, String> concatBiFunction = A_Class::staticMethod;

    System.out.println(concatBiFunction.apply("Basics", "Strong"));
  }
}

class A_Class {

  public static String staticMethod(String a, String b) {
    return a + b;
  }
}
