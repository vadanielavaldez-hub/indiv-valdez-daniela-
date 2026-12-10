package com.joysistvi.s11.discussion;

import java.util.Scanner;
// Program that logs in a user (max 3 attempts), then shows a dashboard based on the role
public class LoginDashboard {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Store the returned role
        String role = login(scanner); //

        // null means the login failed
        if (role == null) {
            System.out.println("Too many failed attempts. Account locked.");
        } else {
            // A valid login: pass the role to the next method
            showDashboard(role);
        }

        scanner.close();
    }
    // String return type: gives back the role ("ADMIN" or "TRAINEE"), or null if the login failed
    static String login(Scanner scanner) {

        // Registered account 1: the admin
        String adminEmail = "jronquillo@joysistvi.edu.ph";
        String adminPassword = "jarethpogi123";

        // Registered account 2: the trainee
        String traineeEmail = "trainee01@joysistvi.edu.ph";
        String traineePassword = "Java@2026";

        int maxAttempts = 3;

        System.out.println("=== LOGIN ===");

        for (int attempt = 1; attempt <= maxAttempts; attempt++) {

            System.out.print("Enter email: ");
            String email = scanner.nextLine().trim();
            System.out.print("Enter password: ");
            String password = scanner.nextLine();

            // equals() is CASE-SENSITIVE: the email and password must match EXACTLY
            // Check the admin account
            if (email.equals(adminEmail) && password.equals(adminPassword)) {
                return "ADMIN";
            }

            // Check the trainee account
            if (email.equals(traineeEmail) && password.equals(traineePassword)) {
                return "TRAINEE";
            }

            // We only reach this line when no account matched
            System.out.println("Invalid email or password.");

            int remaining = maxAttempts - attempt;
            if (remaining > 0) {
                System.out.println("Attempts left: " + remaining);
            }
        }

        // All 3 attempts failed: null means "no role"
        return null;
    }

    // void: this method only DISPLAYS the dashboard
    static void showDashboard(String role) {

        // Decide which dashboard to show based on the role
        if (role.equals("ADMIN")) {
            showAdminDashboard();
        } else {
            showUserDashboard(role);
        }
    }

    static void showAdminDashboard() {
        System.out.println("\n=========================");
        System.out.println("     ADMIN DASHBOARD     ");
        System.out.println("=========================");
        System.out.println("1. Manage users");
        System.out.println("2. View all activities");
        System.out.println("3. Reports");
    }

    static void showUserDashboard(String role) {
        System.out.println("\n=========================");
        System.out.println("     USER DASHBOARD      ");
        System.out.println("=========================");
        System.out.println("Role: " + role);
        System.out.println("1. View my activities");
        System.out.println("2. Check results");

    }

    // SOC Principle
}