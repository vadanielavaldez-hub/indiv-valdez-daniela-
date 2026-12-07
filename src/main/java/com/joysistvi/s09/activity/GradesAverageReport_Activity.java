package com.joysistvi.s09.activity;

import java.util.Scanner;

public class GradesAverageReport_Activity {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int studentCount = scanner.nextInt();

        System.out.print("Enter number of subjects: ");
        int subjectCount = scanner.nextInt();
        scanner.nextLine(); // Clear leftover newline

        String[] subjects = new String[subjectCount];
        System.out.println("\nEnter subject names:");
        for (int j = 0; j < subjectCount; j++) {
            System.out.print("Subject " + (j + 1) + ": ");
            subjects[j] = scanner.nextLine().trim();
        }

        String[] students = new String[studentCount];
        double[][] grades = new double[studentCount][subjectCount];
        double[] averages = new double[studentCount];

        for (int i = 0; i < studentCount; i++) {
            System.out.print("\nName of Student " + (i + 1) + ": ");
            students[i] = scanner.nextLine().trim();

            System.out.println("Enter grades for each subject:");
            double rowSum = 0;
            for (int j = 0; j < subjectCount; j++) {
                System.out.print(subjects[j] + ": ");
                grades[i][j] = scanner.nextDouble();
                rowSum += grades[i][j];
            }
            scanner.nextLine(); // Clear leftover newline before next student name

            averages[i] = (subjectCount > 0) ? (rowSum / subjectCount) : 0.0;
        }

        // Compute column widths dynamically for clean alignment
        int studentColWidth = "Student".length();
        for (String name : students) {
            if (name.length() > studentColWidth) {
                studentColWidth = name.length();
            }
        }
        studentColWidth += 2;

        int[] subjectColWidths = new int[subjectCount];
        String[] formattedGrades = new String[studentCount * subjectCount];
        for (int j = 0; j < subjectCount; j++) {
            int maxWidth = subjects[j].length();
            for (int i = 0; i < studentCount; i++) {
                double val = grades[i][j];
                String label = (val == Math.rint(val))
                        ? String.valueOf((long) val)
                        : String.format("%.2f", val);
                formattedGrades[i * subjectCount + j] = label;
                if (label.length() > maxWidth) {
                    maxWidth = label.length();
                }
            }
            subjectColWidths[j] = maxWidth + 2;
        }

        String[] formattedAverages = new String[studentCount];
        int avgColWidth = "Average".length();
        for (int i = 0; i < studentCount; i++) {
            formattedAverages[i] = String.format("%.2f", averages[i]);
            if (formattedAverages[i].length() > avgColWidth) {
                avgColWidth = formattedAverages[i].length();
            }
        }
        avgColWidth += 2;

        System.out.println("\nGrades Report");
        printBorder(studentColWidth, subjectColWidths, avgColWidth);

        // Header row
        System.out.print("| " + padRight("Student", studentColWidth - 1));
        for (int j = 0; j < subjectCount; j++) {
            System.out.print("| " + padRight(subjects[j], subjectColWidths[j] - 1));
        }
        System.out.println("| " + padRight("Average", avgColWidth - 1) + "|");

        printBorder(studentColWidth, subjectColWidths, avgColWidth);

        // Student rows
        for (int i = 0; i < studentCount; i++) {
            System.out.print("| " + padRight(students[i], studentColWidth - 1));
            for (int j = 0; j < subjectCount; j++) {
                String cell = formattedGrades[i * subjectCount + j];
                System.out.print("| " + padRight(cell, subjectColWidths[j] - 1));
            }
            System.out.println("| " + padRight(formattedAverages[i], avgColWidth - 1) + "|");
        }

        printBorder(studentColWidth, subjectColWidths, avgColWidth);

        scanner.close();
    }

    private static void printBorder(int studentColWidth, int[] subjectColWidths, int avgColWidth) {
        System.out.print("+" + "-".repeat(studentColWidth + 1));
        for (int width : subjectColWidths) {
            System.out.print("+" + "-".repeat(width + 1));
        }
        System.out.println("+" + "-".repeat(avgColWidth + 1) + "+");
    }

    private static String padRight(String text, int targetLength) {
        if (text.length() >= targetLength) {
            return text;
        }
        return text + " ".repeat(targetLength - text.length());
    }
}