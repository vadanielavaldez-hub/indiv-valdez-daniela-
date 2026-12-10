package com.joysistvi.s11.discussion;

public class JavaMethod {
    // syntax
    /*
        returnType methodName(parameters){
            // method body
        }
     */

    // starting point of program's execution
    public static void main(String[] args) {
        // Method invocation only requires method signature
        greet("Winter");
        sum(50, 100, 150);

    }
    // Does a task and gives nothing back
    // Method greet() will only display something, it gives nothing back
    static void greet(String name){
        print(name);
    }

    static void print(String wordToPrint) {
        System.out.println(wordToPrint);
    }

    // Does a task and gives a value back
    static int sum(int a, int b, int c) {
        return a + b + c;
    }

}