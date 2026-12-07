package com.joysistvi.s10.discussion;

import java.util.Scanner;

public class StringClass {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String middleName = "Leonardo";
        char middleInitial = middleName.charAt(0);
        // System.out.println(middleInitial);
        // method chaining
       // System.out.println("Enter Y to proceed");

        System.out.println(middleName.length());
        System.out.println(middleName.toUpperCase());
        System.out.println(middleName.toLowerCase());
    }
}
