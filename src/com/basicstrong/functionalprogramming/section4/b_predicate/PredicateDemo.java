package com.basicstrong.functionalprogramming.section4.b_predicate;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class PredicateDemo {

    public static void main(String[] args) {
        // Example usage of Predicate to filter lists
        // Here using Predicate to filter lists based on different conditions

        List<String> stringListlist = List.of("Basics", "", "Strong", "BasicsStrong");

        Predicate<String> isEmpty = str -> !str.isEmpty();
        System.out.println("Filtered List 1: " + filterList(stringListlist, isEmpty));

        Predicate<String> containsBasics = str -> str.contains("Basics");
        System.out.println("Filtered List 2: " + filterList(stringListlist, containsBasics));

        List<Integer> integerList = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        Predicate<Integer> isEven = num -> num % 2 == 0;
        System.out.println("Even Numbers: " + filterList(integerList, isEven));
    }

    // This method filters a list based on a given predicate.
    // Here we can pass a list of any type and a method that defines the different behavior logic to filter a list.
    private static <T> List<T> filterList(List<T> list, Predicate<T> predicate) {
        List<T> filteredList = new ArrayList<>();

        for(T item: list) {
            if(predicate.test(item)) {
                filteredList.add(item);
            }
        }

        return filteredList;
    }
}


