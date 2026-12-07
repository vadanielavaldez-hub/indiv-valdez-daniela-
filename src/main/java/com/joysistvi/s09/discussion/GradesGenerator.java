package com.joysistvi.s09.discussion;

import java.util.Scanner;

public class GradesGenerator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] subjects = {"Filipino", "English", " Java"};
        int [] grades = new int[subjects.length];
        System.out.println("Student name: ");
        String  studName = scanner.nextLine();

        for (int i = 0; i < subjects.length; i++) {
            System.out.println(subjects[i] + "grades");
            grades[i] = scanner.nextInt();
        }

        System.out.println("\n ------------- Grades Report -------------------------");
        System.out.println("--------------------------------------------------------");
        System.out.printf("%-15s | %-12s | %-12s | %-12s%n",
                "Student", subjects[0], subjects[1], subjects[2]);
        System.out.println("--------------------------------------------------------");
        System.out.printf("%-15s | %-12d | %-12d | -12d%n",
                studName, grades[0], grades[1], grades[2]);
        System.out.println("--------------------------------------------------------");
        scanner.close();

    }
}
