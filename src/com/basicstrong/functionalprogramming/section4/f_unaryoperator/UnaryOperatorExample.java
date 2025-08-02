package com.basicstrong.functionalprogramming.section4.f_unaryoperator;

import java.util.ArrayList;
import java.util.List;
import java.util.function.UnaryOperator;

public class UnaryOperatorExample {

    public static void main(String[] args) {

        /*
        * UnaryOperator is a functional interface that input of type T and returns a value of the same type T.
        * It extends the Function<> interface only, but it passes the same type as input and output to Function<>.
        *
        * In below example, to pass integer and return the square of that integer.
        * So input parameter type and output return type are of the same type Integer.
        * */

        List<Integer> integerList = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        UnaryOperator<Integer> squareUnaryOperator = num -> num * num;

        List<Integer> squaredList = performOperation(integerList, squareUnaryOperator);

        System.out.println("Squared List: " + squaredList);
    }

    private static <T> List<T> performOperation(List<T> list, UnaryOperator<T> unaryOperator) {
        List<T> resultList = new ArrayList<>();

        for (T item : list) {
            resultList.add(unaryOperator.apply(item));
        }

        return resultList;
    }
}
