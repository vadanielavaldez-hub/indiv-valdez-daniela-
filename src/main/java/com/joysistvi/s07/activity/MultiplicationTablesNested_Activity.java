package com.joysistvi.s07.activity;

import java.util.Scanner;

public class MultiplicationTablesNested_Activity {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter number: ");
        int number = scanner.nextInt();

        System.out.println("Multiplication Table of " + number);
        for (int i = 1;  i <= 10; i++) {
            System.out.println(number + " x " + i + " = " + (number * i));
        }
        scanner.close();

    }
}
