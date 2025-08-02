package com.basicstrong.functionalprogramming.section6;

import java.util.Optional;

public class A_OptionalCreation {

  public static void main(String[] args) {
    String value = "Hello, World!";

    /*
    * Optional.of() creates an Optional containing the specified non-null value.
    * Here, we are creating an Optional with the value "Hello, World!".
    * String is wrapped in an Optional.
    * */
    Optional<String> optional = Optional.of(value);

    /*
    * Creates an empty Optional.
    * Optional.empty() creates an Optional with no value.
    * */
    Optional<Integer> emptyOptional = Optional.empty();

    /*
    * Optional.ofNullable() creates an Optional that may or may not contain a value.
    * It can be null or non-null.
    * */
    Optional<String> nullableOptional = Optional.ofNullable(value);
    Optional<String> nullableEmptyOptional = Optional.ofNullable(null);

  }
}
