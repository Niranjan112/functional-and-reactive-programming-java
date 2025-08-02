package com.basicstrong.functionalprogramming.section3.lambdaexample3_4;

public class LambdaExample4 {

    public static void main(String[] args) {

        // Method with a multiple statement at implementation body

        LengthOfString getLen = str -> {
            int l = str.length();

            System.out.println("The length of string is " + l);

            return l;
        };

        int length = getLen.length("Niranjan");
        System.out.println(length);
    }
}
