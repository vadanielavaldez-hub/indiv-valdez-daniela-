package com.joysistvi.s06.activity;

import java.util.Scanner;

public class LoadRegistrationSimulator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String ussdCode;
        do {
            System.out.println("Dial *143# to access Globe Services");
            System.out.print("Enter USSD Code: ");
            ussdCode = scanner.nextLine().trim();

            if (!ussdCode.equals("*143#")) {
                System.out.println("Invalid USSD code. Please dial *143#.\n");
            }
        } while (!ussdCode.equals("*143#"));

        System.out.println("\n- Load Registration *");
        System.out.println("    [1] Go+");
        System.out.println("    [2] Go");
        System.out.println("    [3] GoEXTRA");
        System.out.println("    [4] UNLI 5G");
        System.out.println("    [5] ALLNET");
        System.out.print("Enter a choice: ");
        int mainChoice = scanner.nextInt();

        String promoName = "";
        String promoDetails = "";
        boolean validPromo = true;

        switch (mainChoice) {
            case 1:
                System.out.println("\n        *** Go+ Promos ***");
                System.out.println("    [1] Go+99");
                System.out.println("    [2] Go+129");
                System.out.println("    [3] Go+149");
                System.out.print("Enter a choice: ");
                int goPlusChoice = scanner.nextInt();

                switch (goPlusChoice) {
                    case 1:
                        promoName = "Go+99";
                        promoDetails = "Get 8 GB for all sites + 8GB";
                        break;
                    case 2:
                        promoName = "Go+129";
                        promoDetails = "Get 10 GB for all sites + 10GB";
                        break;
                    case 3:
                        promoName = "Go+149";
                        promoDetails = "Get 12 GB for all sites + 12GB";
                        break;
                    default:
                        validPromo = false;
                        break;
                }
                break;

            case 2:
                System.out.println("\n        *** Go Promos ***");
                System.out.println("    [1] Go50");
                System.out.println("    [2] Go90");
                System.out.println("    [3] Go120");
                System.out.print("Enter a choice: ");
                int goChoice = scanner.nextInt();

                switch (goChoice) {
                    case 1:
                        promoName = "Go50";
                        promoDetails = "Get 5 GB for all sites";
                        break;
                    case 2:
                        promoName = "Go90";
                        promoDetails = "Get 8 GB for all sites";
                        break;
                    case 3:
                        promoName = "Go120";
                        promoDetails = "Get 10 GB for all sites";
                        break;
                    default:
                        validPromo = false;
                        break;
                }
                break;

            case 3:
                System.out.println("\n        *** GoEXTRA Promos ***");
                System.out.println("    [1] GoEXTRA99");
                System.out.println("    [2] GoEXTRA129");
                System.out.println("    [3] GoEXTRA149");
                System.out.print("Enter a choice: ");
                int goExtraChoice = scanner.nextInt();

                switch (goExtraChoice) {
                    case 1:
                        promoName = "GoEXTRA99";
                        promoDetails = "Get 8 GB for all sites + unli all-net texts";
                        break;
                    case 2:
                        promoName = "GoEXTRA129";
                        promoDetails = "Get 10 GB for all sites + unli all-net texts";
                        break;
                    case 3:
                        promoName = "GoEXTRA149";
                        promoDetails = "Get 12 GB for all sites + unli all-net texts";
                        break;
                    default:
                        validPromo = false;
                        break;
                }
                break;

            case 4:
                System.out.println("\n        *** UNLI 5G Promos ***");
                System.out.println("    [1] UNLI 5G 99");
                System.out.println("    [2] UNLI 5G 149");
                System.out.println("    [3] UNLI 5G 199");
                System.out.print("Enter a choice: ");
                int unli5gChoice = scanner.nextInt();

                switch (unli5gChoice) {
                    case 1:
                        promoName = "UNLI 5G 99";
                        promoDetails = "Unli 5G data + all-net calls and texts";
                        break;
                    case 2:
                        promoName = "UNLI 5G 149";
                        promoDetails = "Unli 5G data + extra shareable data";
                        break;
                    case 3:
                        promoName = "UNLI 5G 199";
                        promoDetails = "Unli 5G data + high-priority access";
                        break;
                    default:
                        validPromo = false;
                        break;
                }
                break;

            case 5:
                System.out.println("\n        *** ALLNET Promos ***");
                System.out.println("    [1] ALLNET99");
                System.out.println("    [2] ALLNET149");
                System.out.println("    [3] ALLNET199");
                System.out.print("Enter a choice: ");
                int allnetChoice = scanner.nextInt();

                switch (allnetChoice) {
                    case 1:
                        promoName = "ALLNET99";
                        promoDetails = "Unli all-net calls and texts + data allocation";
                        break;
                    case 2:
                        promoName = "ALLNET149";
                        promoDetails = "Unli all-net calls and texts + extended data";
                        break;
                    case 3:
                        promoName = "ALLNET199";
                        promoDetails = "Unli all-net calls and texts + bonus data";
                        break;
                    default:
                        validPromo = false;
                        break;
                }
                break;

            default:
                validPromo = false;
                break;
        }

        if (!validPromo) {
            System.out.println("Invalid selection. Ending program.");
            scanner.close();
            return;
        }

        System.out.println("\n        *** " + promoName + " Promo ***");
        System.out.println("-> " + promoDetails);
        System.out.println("    [1] Subscribe");
        System.out.println("    [2] Exit");
        System.out.print("Enter a choice: ");
        int actionChoice = scanner.nextInt();

        if (actionChoice == 1) {
            System.out.println("\nYou are now subscribed to " + promoName);
        } else if (actionChoice == 2) {
            // Ends the program immediately
        } else {
            System.out.println("Invalid choice. Ending program.");
        }

        scanner.close();
    }
}