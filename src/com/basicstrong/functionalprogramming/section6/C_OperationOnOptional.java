package com.basicstrong.functionalprogramming.section6;

import java.util.Optional;

public class C_OperationOnOptional {

  public static void main(String[] args) {
    Optional<String> optional = Optional.of("Value");
    Optional<String> emptyOptional = Optional.empty();

    /*
    * map() method applies a function to the value inside the Optional if it is present.
    * Return value will be replaced with the actual value in the Optional.
    * If the Optional is empty, it returns an empty Optional.
    * */
    Optional<String> mappedOptional = optional.map(val -> "Replaced");
    System.out.println("Mapped Optional: " + mappedOptional.get());

    // If the Optional is empty, map() will return an empty Optional
    // Using orElse() to provide a default value if no optional value is not present
    Optional<String> mappedEmptyOptional = emptyOptional.map(val -> "Replaced")
        .orElse("No Value").describeConstable();
    System.out.println("Empty Optional after map(): " + mappedEmptyOptional.get());


    /*
    * filter() method is used to filter the value inside the Optional based on a predicate.
    * If the value matches the predicate, it returns an Optional containing that value.
    * Else, it returns an empty Optional.
    * */
    Optional<String> filteredOptional = optional.filter(val -> val.equalsIgnoreCase("Value"));
    System.out.println("Filtered Optional: " + filteredOptional.get());

    /*
    * flatMap() method is similar to map(), but it is used when the function returns an Optional.
    * It applies the function to the value inside the Optional if it is present.
    * If the function returns an Optional, flatMap() will flatten the result.
    * If the Optional is empty, it returns an empty Optional.
    * */
    Optional<String> flatMappedOptional = optional.flatMap(val -> Optional.of("Replaced FlatMap"));
    System.out.println("FlatMapped Optional: " + flatMappedOptional.get());
  }

}
