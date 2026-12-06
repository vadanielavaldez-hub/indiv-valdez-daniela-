package com.joysistvi.s07.discussion;

public class NestedForLoopStatement {

    public static void main(String[] args) {
        // syntax of nested for loop
        /*
            for (){
                for (){

                }
            }
         */

        //              6
        for (int i = 1; i <= 5; i++) { // outer loop
            System.out.println(i);
            // it runs fully 5 times
            // whenever outer loop executes, inner loop executes completely
            //              1
            for (int j = 1; j <= 5; j++) { // inner loop
                System.out.println("\t" + j);
            }
        }
        // Program that displays a rectangle of star (3 rows, 5 columns)
        //                  2
        for (int row = 1; row <= 5; row++) {
            //                  1 <= 2
            for (int col = 1; col <= row; col++) {
                System.out.print("* ");
            }

            System.out.println(); // new line
        }

        /*
         *
         * *
         * * *
         * * *
         * * * *

         */
    }
}