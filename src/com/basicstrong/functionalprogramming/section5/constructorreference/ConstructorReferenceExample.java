package com.basicstrong.functionalprogramming.section5.constructorreference;

import java.util.Date;
import java.util.function.BiFunction;
import java.util.function.Function;

public class ConstructorReferenceExample {

  public static void main(String[] args) {

    /*
    * Constructor Reference Example,
    * Here, we are using a constructor reference to create a new Thread instance.
    * Format of Constructor Reference: ClassName::new
    * (runnable) -> new Thread(runnable) can be replaced with Thread::new
    * if the incoming arg in lambda can be passed to Thread constructor, then we can use constructor reference.
    * */

    Function<Runnable, Thread> getNewThreadFunc = Thread::new;

    Runnable runnableTask1 = () -> System.out.println("Task 1 is running at " + new Date());
    Runnable runnableTask2 = () -> System.out.println("Task 2 is running at " + new Date());
    Runnable runnableTask3 = () -> System.out.println("Task 3 is running at " + new Date());

    getNewThreadFunc.apply(runnableTask1).start();
    getNewThreadFunc.apply(runnableTask2).start();
    getNewThreadFunc.apply(runnableTask3).start();


    // (runnable, threadName) -> new Thread(runnable, threadName) can be replaced with Thread::new
    // here we are using constructor reference with two parameters.
    BiFunction<Runnable, String, Thread> getNewThreadBiFunc = Thread::new;

    Runnable runnableTask4 = () -> System.out.println(Thread.currentThread().getName() + " is running at " + new Date());
    Runnable runnableTask5 = () -> System.out.println(Thread.currentThread().getName() + " is running at " + new Date());
    Runnable runnableTask6 = () -> System.out.println(Thread.currentThread().getName() + " is running at " + new Date());

    getNewThreadBiFunc.apply(runnableTask4, "T4").start();
    getNewThreadBiFunc.apply(runnableTask5, "T5").start();
    getNewThreadBiFunc.apply(runnableTask6, "T6").start();
  }

}
