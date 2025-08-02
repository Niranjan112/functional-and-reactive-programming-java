package com.basicstrong.functionalprogramming.section6;

import java.util.Optional;

public class B_UnwrapOptionalToGetValue {

  public static void main(String[] args) {

    Integer a = 10;

    Optional<Integer> integerOptional = Optional.of(a);
    Optional<Integer> emptyIntegerOptional = Optional.empty();

    /*
    * get() method is used to retrieve the wrapped value from an Optional.
    * Using get() is safe only if you are sure that the Optional is not empty.
    * If the Optional is empty, calling get() will throw a NoSuchElementException.
    * So it is risky to use get() as it can lead to runtime exceptions if value is not present.
    * */
    Integer integerVal1 = integerOptional.get();
    System.out.println("Value from Optional using get(): " + integerVal1);

//    Integer emptyVal1 = emptyIntegerOptional.get(); // This will throw NoSuchElementException
//    System.out.println("Value from empty Optional using get(): " + emptyVal1);

    /*
    * iSPresent() method checks if the Optional contains a value.
    * If contains a value, it returns true else false.
    * If it is true, you can safely call get() to retrieve the value.
    * This is a safer way to handle Optionals, as it avoids exceptions.
    * */
    Integer integerVal2 = integerOptional.isPresent() ? integerOptional.get() : 0;
    System.out.println("\nValue from Optional using isPresent() and get(): " + integerVal2);

    Integer emptyOptional2 = emptyIntegerOptional.isPresent() ? emptyIntegerOptional.get() : 0;
    System.out.println("Value from Optional using isPresent() and get(): " + emptyOptional2);

    /*
    * orElse() method provides a way to retrieve the value from an Optional.
    * If the Optional contains a value, it returns that value.
    * Else, it returns the value provided as an argument to orElse().
    * It is better than above approach where we used isPresent() and get()
    * */
    Integer integerVal3 = integerOptional.orElse(0);
    System.out.println("\nValue from Optional using orElse(): " + integerVal3);

    Integer emptyOptional3 = emptyIntegerOptional.orElse(0);
    System.out.println("Value from Optional using orElse(): " + emptyOptional3);

    /*
    * orElseGet() method is similar to orElse(), but it takes a Supplier functional interface as an argument.
    * If the Optional contains a value, it returns that value which is present.
    * Else, it calls the Supplier to get a default value.
    * In terms of performance, orElseGet() is more efficient than orElse().
    * As orElse() evaluates the default value even if the Optional is not empty which is not necessary if value is present.
    * OrElseGet() only evaluates the supplier and return value when the Optional is empty.
    * */
    Integer integerVal4 = integerOptional.orElseGet(() -> 0);
    System.out.println("\nValue from Optional using orElseGet(): " + integerVal4);

    Integer emptyOptional4 = emptyIntegerOptional.orElseGet(() -> 0);
    System.out.println("Value from Optional using orElseGet(): " + emptyOptional4);

    /*
    * orElseThrow() method is used to retrieve the value from an Optional.
    * If the Optional contains a value, it returns that value.
    * Else, it throws an exception which is return by a Supplier.
    * */
    Integer integerVal5 = integerOptional.orElseThrow(IllegalArgumentException::new);
    System.out.println("\nValue from Optional using orElseThrow(): " + integerVal5);

//    Integer emptyOptional5 = emptyIntegerOptional.orElseThrow(IllegalArgumentException::new);
//    System.out.println("Value from empty Optional using orElseThrow(): " + emptyOptional5);

    /*
    * orElseThrow() method can also be used without any argument.
    * In this case, it throws a NoSuchElementException if the Optional is empty.
    * orElseThrow() without argument is useful when you want to throw a default exception
    * orElseThrow() vs get() does same thing but orElseThrow() is more readable and expressive.
    * */
    Integer integerVal6 = integerOptional.orElseThrow();
    System.out.println("Value from Optional using orElseThrow() with argument: " + integerVal6);

    Integer emptyOptional6 = emptyIntegerOptional.orElseThrow();
    System.out.println("Value from empty Optional using orElseThrow() with no argument: " + emptyOptional6);
  }

}
