package com.joysistvi.s09.discussion;

import java.util.Scanner;

public class JaggedArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //fixed for 2 rows and every rows has 4 columns
        // string[][] planets = new String[2][4];

        String[][] groups = new String[2][];
        // give eacg row its own size
        groups[0] = new String[4];
        groups[1] = new String[2];

        for (int row = 0; row < groups.length; row++) { // outer loop
           for (int column = 0; column < groups[row].length; column++) {
               System.out.println("Enter group[" + row + "][" + column + "]: ");
               groups[row][column] = scanner.nextLine();
           }
            System.out.println();
        }
        System.out.println("\nTraversing a multi-dimensional array using nested for each loop");
        for (String[] row : groups) {
            for (String column : row) {
                System.out.println(column);
            }
            System.out.println();
        }

    }
}
