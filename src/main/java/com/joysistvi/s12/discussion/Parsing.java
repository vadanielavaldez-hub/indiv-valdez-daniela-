package com.joysistvi.s12.discussion;

import java.util.Scanner;

public class Parsing {

    static Scanner scanner = new Scanner(System.in);

    // Parsing -> is the process of converting data from String to another data type and vice versa.
    public static void main(String[] args) {
        int number = 123;

//        String newNumber = String.valueOf(number);
//        System.out.println(newNumber);
//
//        String num = "123x";
//
//        int newNum = Integer.parseInt(num);
//        System.out.println(newNum);

        getInput("Enter choice: ");
    }

    // helper method for getting input from the user
    // keeps asking until the users enter a valid integer
    static int getInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim(); // 12x

            try {
                return Integer.parseInt(input); // NumberFormatException
            } catch (Exception e) {
                System.out.println("Invalid Input. Please enter a number.");
            }
        }
    }
}