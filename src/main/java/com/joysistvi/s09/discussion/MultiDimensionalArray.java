package com.joysistvi.s09.dicussion;

import java.util.Scanner;

public class MultiDimensionalArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[][] numbers = { {1,2,3,4,5}, {6,7,8,9}, {2,4,6,8,10} };

     // String[][] planets = {
//
//                {"Mercury", "Earth", "Venus", "Mars"},    // 0
//                {"Jupiter", "Saturn", "Uranus"}// 1
//        };
        System.out.print("Enter size of rows: "); // 5
        int rowSize = scanner.nextInt(); // 5 rows

        System.out.print("Enter size of columns: ");
        int colSize = scanner.nextInt();
        scanner.nextLine(); // consume buffer

        String[][] planets = new String[rowSize][colSize];
        for (int row = 0; row < planets.length; row++) { // outer loop
            for (int column = 0; column < planets[row].length; column++){ // inner loop

                System.out.print("Enter planet[" + row + "][" + column + "]: ");
                planets[row][column] = scanner.nextLine();
            }
            System.out.println();
        }
        System.out.println("\nTraversing a multi-dimensional array using nested for each loop");
        for (String[] row : planets) {
            for (String column : row) {
                System.out.println(column);
            }
            System.out.println();
        }






        //System.out.println(numbers[][]);
//        System.out.println(planets[0][1]);
//        System.out.println(planets[0][2]);
//        System.out.println(numbers[1][4]);

        //System.out.println(planets.length);
        //System.out.println(numbers[1].length);


//        System.out.println("Traversing a multi-dimensional array using nested for loop");




    }
}