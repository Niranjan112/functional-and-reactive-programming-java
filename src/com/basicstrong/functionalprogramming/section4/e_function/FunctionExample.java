package com.basicstrong.functionalprogramming.section4.e_function;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class FunctionExample {

    public static void main(String[] args) {

        /*
        * Function is a functional interface that represents a function that takes one argument and produces a result.
        * It takes an input of type T and returns a result of type R.
        * Input and output types can be different or can be same as well.
        *
        * Below, we send String as input and return length of String Integer as output.
        * */

        List<String> stringList = List.of("Basics", "", "Strong", "BasicsStrong");

        Function<String, Integer> getLengthOfString = str -> str.length();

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
