package com.joysistvi.s05.discussion;

import java.util.Scanner;

public class NestedIf {
    public static void main(String[] args) {
        // Program that identifies the equivalent remarks of a grade
        // Validation

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter grade: ");
        int grade = scanner.nextInt();

        String remark = "";

        // Guard Clause / Early Exit
        if (grade < 0 || grade > 100) {
            System.out.println("Invalid Grade");
            scanner.close();
            return; // exit method
        }

        if (grade >= 90) { // 90 - 100
            remark = "A";
        } else if (grade > 80) { // 80 - 89
            remark = "B";
        } else if (grade >= 75) { // 75 - 79
            remark = "C";
        } else {
            remark = "F"; // 74 below
        }
        System.out.println("Remark: " + remark);
        scanner.close();

//        System.out.println("==================================");
//        System.out.println("\tAGE CATEGORIZER ACTIVITY\t");
//        System.out.println("==================================");
    }
}

/*
    int grade = 105;

        String remark = "";

        // Nested If Statement
        // 0 - 100
        if (grade >= 0 && grade <= 100) { // outer if

            // inner if
            if (grade >= 90) { // 90 - 100
                remark = "A";
            } else if (grade > 80){ // 80 - 89
                remark = "B";
            } else if (grade >= 75) { // 75 - 79
                remark = "C";
            } else {
                remark = "F"; // 74 below
            }
            System.out.println("Remark: " + remark);
        } else {
            System.out.println("Invalid Grade");
        }
 */