package com.basicstrong.functionalprogramming.section5.methodreference.object;

import java.util.List;
import java.util.function.Consumer;

public class ObjectInstanceMethodReferenceExample {

  public static void main(String[] args) {

    /*
    * Example of Object, and it's Instance Method Reference
    * Here, method reference to an instance method of an existing object is used.
    * Format of Object Method Reference: objectName::instanceMethodName
    * If the method signature matches the functional interface, then we can use method reference.
    * In below example, printNumbersConsumer accepts an argument but return type is void.
    * So System.out.println also accepts an argument returning void.
    * So we can use method reference here.
    * */

    List<Integer> integerList = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

    Consumer<Integer> printNumbersConsumer = System.out::println;

    print(integerList, printNumbersConsumer);

  }

  private static <T> void print(List<T> list, Consumer<T> consumer) {
    for(T item: list) {
      consumer.accept(item);
    }
  }

}
