package com.joysistvi.s12.discussion;

import java.util.Scanner;

public class LoadRegistrationCLI {

    static Scanner scanner = new Scanner(System.in);
    static boolean running = true;

    public static void main(String[] args) {
        dialUssdCode();
    }

    static void dialUssdCode() {
        // 1. Dial the USSD Code
        clearScreen();
        System.out.println("Dial *143# to access Globe Services");
        System.out.print("Enter USSD Code: ");
        String ussdCode = scanner.nextLine().trim();

        if (!ussdCode.equals("*143#")) {
            System.out.println("Invalid USSD code.");
            return;
        }

        promptMainMenu();
    }

    static void promptMainMenu() {

        while (running) {
            // 2. Main Menu: Load Registration
            clearScreen();
            System.out.println("\n- Load Registration *");
            System.out.println("    [1] Go+");
            System.out.println("    [2] Go");
            System.out.println("    [3] GoEXTRA");
            System.out.println("    [4] UNLI 5G");
            System.out.println("    [5] ALLNET");

            int mainChoice = getInput("Enter a choice: ");

            // 3. Promo Menus (Sub-menus)
            switch (mainChoice) {
                case 1 -> goPlusPromo();
                case 2 -> goPromo();
                case 0 -> { return; }
                default -> System.out.println("Invalid Input. Please try again.");
            }
        }

    }

    static void goPlusPromo() {
        System.out.println("\n        *** Go+ Promos ***");
        System.out.println("    [1] Go+99");
        System.out.println("    [2] Go+129");
        System.out.println("    [3] Go+149");

        int goPlusSubChoice = getInput("Enter a choice: ");

        switch (goPlusSubChoice) {
            case 1 ->  promoDetailsMenu("Go+99", 8, 8);
            case 2 ->  promoDetailsMenu("Go+129", 16, 16);
            case 3 ->  promoDetailsMenu("Go+149", 32, 32);
            case 4 -> { return; }
        }
    }

    static void goPromo() {
        System.out.println("\n        *** Go Promos ***");
        System.out.println("    [1] Go50");
        System.out.println("    [2] Go90");
        System.out.println("    [3] Go120");

        int goSubChoice = getInput("Enter a choice: ");

        switch (goSubChoice) {
            case 1 -> promoDetailsMenu("Go50", 5, 3);
            case 2 -> promoDetailsMenu("Go90", 8, 5);
            case 3 -> promoDetailsMenu("Go120", 12, 8);
            case 4 -> { return; }

        }
    }

    static void promoDetailsMenu(String selectedPromo, int gb, int freeGb) {

        while (running) {
            System.out.println("\n        *** " + selectedPromo + " Promo ***");
            System.out.println("-> Get " + gb + " GB for all sites + " + freeGb + " GB.");
            System.out.println("    [1] Subscribe");
            System.out.println("    [2] Exit");

            int actionChoice = getInput("Enter a choice: ");

            if (actionChoice == 1) {
                System.out.println("\nYou are now subscribed to " + selectedPromo);
                running = false;
            } else if (actionChoice == 2) {
                System.out.println("\nExiting.....");
                running = false;
            } else {
                System.out.println("Invalid choice.");
            }
        }

    }

    static int getInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim(); // 12x

            try {
                return Integer.parseInt(input); // NumberFormatException
            } catch (Exception e) {
                System.out.println("Invalid Input. Please enter a number.");
            }
        }
    }


    // Clears the terminal using ANSI escape codes
    public static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }






}