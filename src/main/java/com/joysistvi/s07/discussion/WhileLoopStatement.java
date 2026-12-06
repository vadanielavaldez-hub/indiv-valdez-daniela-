package com.joysistvi.s07.discussion;

import java.util.Scanner;

public class WhileLoopStatement {
    public static void main(String[] args) {
        // syntax

        /*
           while (condition) {
           statement / body of the loop
            }
         */

        Scanner scanner = new Scanner (System.in);
        int secret = 8;
        int tries = 0;

        // FLAG VARIABLE
        boolean isCorrect = false;
        while (!isCorrect) {
            System.out.println("Guess the number");
            int guess = scanner.nextInt();
            tries++;

            if (guess ==secret) {
                isCorrect = true;
            }else if (guess <= secret) {
                System.out.println("Total low Try again");
            }else {
                System.out.println("Too high! Try again");
            }
        }
    }
}

//  */
//        // Print number from 1 to 10
//        //
//        int i = 1;
//        while (i <= 10) {
//            System.out.println("i : " + i);
//            i++;
//        }

// int i = 1;
//       while (true) {
//           System.out.println("Daniela");
//           count++;
//
//           if (count > 1000) {
//               break; // break or stop the loop
//           }
//       }
//        System.out.println("Loop ended");