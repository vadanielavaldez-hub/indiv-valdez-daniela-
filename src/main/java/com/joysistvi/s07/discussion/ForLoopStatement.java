package com.joysistvi.s07.discussion;

public class ForLoopStatement {
    public static void main(String[] args) {
        // syntax

        /*
            for (initialization; condition; inc/dec) {
                statement / body of loop
            }
         */
        // Program that computes the sum of the two number from 1 to 10

        // Print your name for 50 times
        for (int i = 0; i < 50; i++) {
            System.out.println("Daniela");
        }
        // Print number for 10 - 5
        for (int i = 10; i >= 5; i--) {
            System.out.println(i);
        }


        int sum = 0; // variable that will store the sum
        // it starts at 0 and is declared OUTSIDE the loop so it can keep the value
        for (int i = 1; i < 11; i++) {
            // Add the current value of i to the sum
            //sum = sum + 1;
            sum +=1;
            // i = i -> sum = 1
            // i = 2 -> sum = 3
            // i = 3 -> sum = 6 ..... and so on
        }
        System.out.println("Sum:"  + sum);
        //This line is OUTSIDE the loop, so it runs only once, after the loop ends
    }

}
