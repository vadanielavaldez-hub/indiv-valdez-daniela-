package com.joysistvi.s08.discussion;

import java.util.Scanner;

public class SingleDimensionalArray {
    public static void main(String[] args) {
        //  0   1  2  3  4 etc - -> indices
        String[] cars = {"Sedan", "SUV", "EV", "Pickup", "Van"};
        // System.out.println(cars[3]); // invoke an element from an array
        // System.out.println(cars.length); // get the length of an array

        //Traverse an array using for loop
        // for (int i = 0; i < cars.length; i++) {
        //     System.out.println(cars[i]);
        // }

        //Traverse an array using for each loop /enhanced for loop
        // for (String car : cars) {
         //   System.out.println(car);
        // }

        Scanner scanner = new Scanner(System.in);
        // Declare an array with specified site only
        int[] numbers = new int [5];
        // accept values for an array using scanner
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number #" + (i + 1) + ": ");            numbers [i] = scanner.nextInt();
        }
        System.out.println("\nPrinting all the elements:");
        for (int number : numbers) {
            System.out.println(number + " ");
        }
        scanner.close();
    }
}