package com.joysistvi.s12.activity;

import java.util.Scanner;
public class LoadRegistrationCLI {

    static Scanner scanner = new Scanner(System.in);
    static boolean running = true;

    public static void main(String[] args) {
        dialUssdCode();
    }

    static void dialUssdCode() {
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
            clearScreen();
            System.out.println("- Load Registration *");
            System.out.println("    [1] Go+");
            System.out.println("    [2] Go");
            System.out.println("    [3] GoEXTRA");
            System.out.println("    [4] UNLI 5G");
            System.out.println("    [5] ALLNET");
            System.out.println("    [0] Exit");

            int mainChoice = getInput("Enter a choice: ");

            switch (mainChoice) {
                case 1 -> goPlusPromo();
                case 2 -> goPromo();
                case 3 -> goExtraPromo();
                case 4 -> unli5GPromo();
                case 5 -> allNetPromo();
                case 0 -> running = false;
                default -> {
                    System.out.println("Invalid Input. Please try again.");
                    pause();
                }
            }
        }
    }

    static void goPlusPromo() {
        boolean inSubmenu = true;

        while (running && inSubmenu) {
            clearScreen();
            System.out.println("        *** Go+ Promos ***");
            System.out.println("    [1] Go+99");
            System.out.println("    [2] Go+129");
            System.out.println("    [3] Go+149");
            System.out.println("    [4] Back");
            System.out.println("    [0] Exit");

            int choice = getInput("Enter a choice: ");

            switch (choice) {
                case 1 -> promoDetailsMenu("Go+99", "Get 8 GB for all sites + 8GB");
                case 2 -> promoDetailsMenu("Go+129", "Insert instructor promo details");
                case 3 -> promoDetailsMenu("Go+149", "Insert instructor promo details");
                case 4 -> inSubmenu = false;
                case 0 -> running = false;
                default -> {
                    System.out.println("Invalid Input. Please try again.");
                    pause();
                }
            }
        }
    }

    static void goPromo() {
        boolean inSubmenu = true;

        while (running && inSubmenu) {
            clearScreen();
            System.out.println("        *** Go Promos ***");
            System.out.println("    [1] Go50");
            System.out.println("    [2] Go90");
            System.out.println("    [3] Go120");
            System.out.println("    [4] Back");
            System.out.println("    [0] Exit");

            int choice = getInput("Enter a choice: ");

            switch (choice) {
                case 1 -> promoDetailsMenu("Go50", "Insert instructor promo details");
                case 2 -> promoDetailsMenu("Go90", "Insert instructor promo details");
                case 3 -> promoDetailsMenu("Go120", "Insert instructor promo details");
                case 4 -> inSubmenu = false;
                case 0 -> running = false;
                default -> {
                    System.out.println("Invalid Input. Please try again.");
                    pause();
                }
            }
        }
    }

    static void goExtraPromo() {
        boolean inSubmenu = true;

        while (running && inSubmenu) {
            clearScreen();
            System.out.println("        *** GoEXTRA Promos ***");
            System.out.println("    [1] GoEXTRA99");
            System.out.println("    [2] GoEXTRA129");
            System.out.println("    [3] GoEXTRA149");
            System.out.println("    [4] Back");
            System.out.println("    [0] Exit");

            int choice = getInput("Enter a choice: ");

            switch (choice) {
                case 1 -> promoDetailsMenu("GoEXTRA99", "Insert instructor promo details");
                case 2 -> promoDetailsMenu("GoEXTRA129", "Insert instructor promo details");
                case 3 -> promoDetailsMenu("GoEXTRA149", "Insert instructor promo details");
                case 4 -> inSubmenu = false;
                case 0 -> running = false;
                default -> {
                    System.out.println("Invalid Input. Please try again.");
                    pause();
                }
            }
        }
    }

    static void unli5GPromo() {
        boolean inSubmenu = true;

        while (running && inSubmenu) {
            clearScreen();
            System.out.println("        *** UNLI 5G Promos ***");
            System.out.println("    [1] UNLI 5G 99");
            System.out.println("    [2] UNLI 5G 149");
            System.out.println("    [3] UNLI 5G 199");
            System.out.println("    [4] Back");
            System.out.println("    [0] Exit");

            int choice = getInput("Enter a choice: ");

            switch (choice) {
                case 1 -> promoDetailsMenu("UNLI 5G 99", "Insert instructor promo details");
                case 2 -> promoDetailsMenu("UNLI 5G 149", "Insert instructor promo details");
                case 3 -> promoDetailsMenu("UNLI 5G 199", "Insert instructor promo details");
                case 4 -> inSubmenu = false;
                case 0 -> running = false;
                default -> {
                    System.out.println("Invalid Input. Please try again.");
                    pause();
                }
            }
        }
    }

    static void allNetPromo() {
        boolean inSubmenu = true;

        while (running && inSubmenu) {
            clearScreen();
            System.out.println("        *** ALLNET Promos ***");
            System.out.println("    [1] ALLNET99");
            System.out.println("    [2] ALLNET149");
            System.out.println("    [3] ALLNET199");
            System.out.println("    [4] Back");
            System.out.println("    [0] Exit");

            int choice = getInput("Enter a choice: ");

            switch (choice) {
                case 1 -> promoDetailsMenu("ALLNET99", "Insert instructor promo details");
                case 2 -> promoDetailsMenu("ALLNET149", "Insert instructor promo details");
                case 3 -> promoDetailsMenu("ALLNET199", "Insert instructor promo details");
                case 4 -> inSubmenu = false;
                case 0 -> running = false;
                default -> {
                    System.out.println("Invalid Input. Please try again.");
                    pause();
                }
            }
        }
    }

    static void promoDetailsMenu(String selectedPromo, String description) {
        while (running) {
            clearScreen();
            System.out.println("        *** " + selectedPromo + " Promo ***");
            System.out.println("-> " + description);
            System.out.println("    [1] Subscribe");
            System.out.println("    [2] Exit");

            int actionChoice = getInput("Enter a choice: ");

            if (actionChoice == 1) {
                System.out.println("\nYou are now subscribed to " + selectedPromo);
                running = false;
            } else if (actionChoice == 2) {
                running = false;
            } else {
                System.out.println("Invalid choice.");
                pause();
            }
        }
    }

    static int getInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid Input. Please enter a number.");
            }
        }
    }

    public static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    private static void pause() {
        System.out.print("Press Enter to continue...");
        scanner.nextLine();
    }
}