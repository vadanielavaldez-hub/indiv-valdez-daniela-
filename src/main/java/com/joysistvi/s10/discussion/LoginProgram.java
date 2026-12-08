package com.joysistvi.s10.discussion;

import java.util.Scanner;

public class LoginProgram {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String registeredEmail = "danivaldez@gmail.com";
        String registeredPassword = "dani123";

        int maxAttempts = 3;
        boolean isLoggedIn = false;

        for (int attempt = 1; attempt <= maxAttempts; attempt++) {
            System.out.println("=== LOGIN (Attempt " + attempt + " of " + maxAttempts + ") ===");
            System.out.print("Enter email: ");
            String email = scanner.nextLine().trim();

            System.out.print("Enter password: ");
            String password = scanner.nextLine();

            if (email.equals(registeredEmail) && password.equals(registeredPassword)) {
                System.out.println("Login successful. Welcome to CodeGo");
                isLoggedIn = true;
                break;
            } else {
                int remaining = maxAttempts - attempt;
                System.out.println("Invalid email or password");
                if (remaining > 0) {
                    System.out.println("Attempts left: " + remaining);
                }
            }
        }

        if (!isLoggedIn) {
            System.out.println("Too many failed attempts. Please try again later.");
        }

        scanner.close();
    }
}

//public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//
//        String access;
//        while(true) {
//            System.out.print("Enter role (ADMIN/TRAINER/TRAINEE): ");
//            String role = scanner.nextLine().trim();
//
//            // toUpperCase() converts the input to ALL CAPS first
//
//            if (role.equalsIgnoreCase("ADMIN")) {
//                access = "Full access: manage users and activity";
//                break;
//            } else if (role.equalsIgnoreCase("TRAINER")) {
//                access = "Can record activities";
//                break;
//            } else if (role.equalsIgnoreCase("TRAINEE")){
//                access = "Can view own submitted activity and check result";
//                break;
//            } else {
//                System.out.println("Invalid Input. Please enter a valid role\n") ;
//            }
//        }
//
//        System.out.println(access);