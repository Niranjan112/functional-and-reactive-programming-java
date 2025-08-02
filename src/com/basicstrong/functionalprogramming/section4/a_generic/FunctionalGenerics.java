package com.basicstrong.functionalprogramming.section4.a_generic;

/*
* T -> Type of the input parameter
* R -> Type of the return value
* */
public interface FunctionalGenerics<T, R> {

    R execute(T input);
}
