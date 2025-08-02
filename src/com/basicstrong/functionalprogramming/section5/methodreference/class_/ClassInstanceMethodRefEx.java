package com.basicstrong.functionalprogramming.section5.methodreference.class_;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class ClassInstanceMethodRefEx {

  public static void main(String[] args) {

    /*
    * Method Reference to an Instance Method of an input object of a particular Class type.
    * Here we do method reference of an object using class name. Format: ClassName::objectMethodName
    * When Lambda function accepts an object as an argument.
    * Then we can reference the instance method of that object.
    * str.length() can be written as String::length
    * length() is not static method but still we are able to reference object method
    * Because we are passing the object, and it's method can be referenced in format ClassName::objectMethodName
    * Accepted argument is object of type String, so compiler will smartly understand to call length() using object which is coming as arg.
    * */

    List<String> stringList = List.of("Basics", "", "Strong", "BasicsStrong");

    Function<String, Integer> getLengthOfString = String::length;

    List<Integer> lengthsOfStrings = mapLength(stringList, getLengthOfString);

    System.out.println(lengthsOfStrings);

  }

  private static <T, R> List<R> mapLength(List<T> list, Function<T, R> function) {
    List<R> resultList = new ArrayList<>();

    for(T item: list) {
      resultList.add(function.apply(item));
    }

    return resultList;
  }
}
