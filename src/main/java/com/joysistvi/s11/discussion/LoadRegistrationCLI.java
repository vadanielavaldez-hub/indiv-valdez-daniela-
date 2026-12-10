package com.joysistvi.s11.discussion;

import java.util.Scanner;

public class LoadRegistrationCLI {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // 1. Dial the USSD Code
        System.out.println("Dial *143# to access Globe Services");
        System.out.print("Enter USSD Code: ");
        String ussdCode = scanner.nextLine().trim();

        if (!ussdCode.equals("*143#")) {
            System.out.println("Invalid USSD code.");
            scanner.close();
            return;
        }
        // 2. Main Menu: Load Registration
        System.out.println("\n- Load Registration *");
        System.out.println("    [1] Go+");
        System.out.println("    [2] Go");
        System.out.println("    [3] GoEXTRA");
        System.out.println("    [4] UNLI 5G");
        System.out.println("    [5] ALLNET");
        System.out.print("Enter a choice: ");
        int mainChoice = scanner.nextInt();

        String selectedPromo = "";
        String promoDetails = "";
        int subChoice = 0;

        // 3. Promo Menus (Sub-menus)
        switch (mainChoice) {
            case 1:
                System.out.println("\n        *** Go+ Promos ***");
                System.out.println("    [1] Go+99");
                System.out.println("    [2] Go+129");
                System.out.println("    [3] Go+149");
                System.out.print("Enter a choice: ");
                subChoice = scanner.nextInt();

                if (subChoice == 1) {
                    selectedPromo = "Go+99";
                    promoDetails = "Get 8 GB for all sites + 8GB";
                } else if (subChoice == 2) {
                    selectedPromo = "Go+129";
                    promoDetails = "Get 10 GB for all sites + 8GB";
                } else if (subChoice == 3) {
                    selectedPromo = "Go+149";
                    promoDetails = "Get 12 GB for all sites + 8GB";
                } else {
                    System.out.println("Invalid choice.");
                    scanner.close();
                    return;
                }
                break;

            case 2:
                System.out.println("\n        *** Go Promos ***");
                System.out.println("    [1] Go50");
                System.out.println("    [2] Go90");
                System.out.println("    [3] Go120");
                System.out.print("Enter a choice: ");
                subChoice = scanner.nextInt();

                if (subChoice == 1) {
                    selectedPromo = "Go50";
                    promoDetails = "Get 5 GB for all sites";
                } else if (subChoice == 2) {
                    selectedPromo = "Go90";
                    promoDetails = "Get 8 GB for all sites";
                } else if (subChoice == 3) {
                    selectedPromo = "Go120";
                    promoDetails = "Get 10 GB for all sites";
                } else {
                    System.out.println("Invalid choice.");
                    scanner.close();
                    return;
                }
                break;

            case 3:
                System.out.println("\n        *** GoEXTRA Promos ***");
                System.out.println("    [1] GoEXTRA99");
                System.out.println("    [2] GoEXTRA129");
                System.out.println("    [3] GoEXTRA149");
                System.out.print("Enter a choice: ");
                subChoice = scanner.nextInt();

                if (subChoice == 1) {
                    selectedPromo = "GoEXTRA99";
                    promoDetails = "Get 8 GB for all sites + Unli Texts";
                } else if (subChoice == 2) {
                    selectedPromo = "GoEXTRA129";
                    promoDetails = "Get 11 GB for all sites + Unli Calls & Texts";
                } else if (subChoice == 3) {
                    selectedPromo = "GoEXTRA149";
                    promoDetails = "Get 15 GB for all sites + Unli Calls & Texts";
                } else {
                    System.out.println("Invalid choice.");
                    scanner.close();
                    return;
                }
                break;

            case 4:
                System.out.println("\n        *** UNLI 5G Promos ***");
                System.out.println("    [1] UNLI 5G 99");
                System.out.println("    [2] UNLI 5G 149");
                System.out.println("    [3] UNLI 5G 199");
                System.out.print("Enter a choice: ");
                subChoice = scanner.nextInt();

                if (subChoice == 1) {
                    selectedPromo = "UNLI 5G 99";
                    promoDetails = "Unlimited 5G data + 2 GB for all sites";
                } else if (subChoice == 2) {
                    selectedPromo = "UNLI 5G 149";
                    promoDetails = "Unlimited 5G data + 4 GB for all sites";
                } else if (subChoice == 3) {
                    selectedPromo = "UNLI 5G 199";
                    promoDetails = "Unlimited 5G data + 6 GB for all sites";
                } else {
                    System.out.println("Invalid choice.");
                    scanner.close();
                    return;
                }
                break;

            case 5:
                System.out.println("\n        *** ALLNET Promos ***");
                System.out.println("    [1] ALLNET99");
                System.out.println("    [2] ALLNET149");
                System.out.println("    [3] ALLNET199");
                System.out.print("Enter a choice: ");
                subChoice = scanner.nextInt();

                if (subChoice == 1) {
                    selectedPromo = "ALLNET99";
                    promoDetails = "Unli Allnet Calls & Texts + 2 GB";
                } else if (subChoice == 2) {
                    selectedPromo = "ALLNET149";
                    promoDetails = "Unli Allnet Calls & Texts + 4 GB";
                } else if (subChoice == 3) {
                    selectedPromo = "ALLNET199";
                    promoDetails = "Unli Allnet Calls & Texts + 6 GB";
                } else {
                    System.out.println("Invalid choice.");
                    scanner.close();
                    return;
                }
                break;

            default:
                System.out.println("Invalid choice.");
                scanner.close();
                return;
        }

        // 4. Promo Details Menu
        System.out.println("\n        *** " + selectedPromo + " Promo ***");
        System.out.println("-> " + promoDetails);
        System.out.println("    [1] Subscribe");
        System.out.println("    [2] Exit");
        System.out.print("Enter a choice: ");
        int actionChoice = scanner.nextInt();

        if (actionChoice == 1) {
            System.out.println("\nYou are now subscribed to " + selectedPromo);
        } else if (actionChoice == 2) {
            // Ends the program immediately
        } else {
            System.out.println("Invalid choice.");
        }

        scanner.close();
    }
}