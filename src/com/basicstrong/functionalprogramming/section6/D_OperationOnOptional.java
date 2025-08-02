package com.basicstrong.functionalprogramming.section6;

import java.util.Optional;
import java.util.stream.Stream;

public class D_OperationOnOptional {

  public static void main(String[] args) {

    Optional<String> optional = Optional.of("Hello, World!");
    Optional<String> emptyOptional = Optional.empty();

    /*
    * ifPresent() method is used to perform an action if the Optional contains a value.
    * It takes a Consumer functional interface as an argument.
    * If the Optional is empty, the action will not be performed and also no exception will be thrown it will simply pass it.
    * */
    optional.ifPresent(value -> System.out.println("Value is present: " + value));
    emptyOptional.ifPresent(value -> System.out.println("This will not be printed as Optional is empty"));

    /*
    * ifPresentOrElse() method is similar to ifPresent(), but it also takes a Runnable action to be executed if the Optional is empty.
    * It performs the action if the Optional contains a value, else it executes the Runnable action
    * */
    optional.ifPresentOrElse(
        value -> System.out.println("Value is present: " + value),
        () -> System.out.println("This will not be printed as Optional is not empty")
    );
    emptyOptional.ifPresentOrElse(
        value -> System.out.println("This will not be printed as Optional is empty"),
        () -> System.out.println("Value is not present, executing else action")
    );

    /*
    * stream() method returns a Sequential Stream containing the same value present in optional.
    * If the Optional is empty, it returns an empty Stream.
    * */
    Stream<String> stream = optional.stream();
    stream.forEach(System.out::println);
    emptyOptional.stream().forEach(System.out::println);

    /*
    * or() method is used to provide an alternative Optional if the current Optional is empty.
    * It takes another Optional as an argument.
    * If the current Optional is not empty, it returns the current Optional.
    * If the current Optional is empty, it returns the provided Optional.
    * We should take care that the provided alternative Optional should not be empty.
    * Else it will throw NullPointerException when we try to access the value.
    * */
    optional.or(() -> Optional.of("Alternative Value"))
        .ifPresent(value -> System.out.println("Value from or(): " + value));
    emptyOptional.or(() -> Optional.of("Alternative Value for Empty Optional"))
        .ifPresent(value -> System.out.println("Value from empty Optional or(): " + value));

    /*
    * equals() method is used to compare two Optionals for equality.
    * It checks if both Optionals contain the same value.
    * If both Optionals are empty, they are considered equal.
    * */
    boolean result1 = optional.equals(Optional.of("Hello, World!")); // true
    boolean result2 = optional.equals(Optional.of("Different Value")); // false
    System.out.println("Optional equals result1: " + result1);
    System.out.println("Optional equals result2: " + result2);

    /*
    * hashCode() method returns the hash code of the value contained in the Optional.
    * If the Optional is empty, it returns 0.
    * */
    System.out.println(optional.hashCode());
    System.out.println(emptyOptional.hashCode());
  }

}
