package com.joysistvi.s06.discussion;

import java.util.Scanner;

public class AtmMenu {
    public static void main(String[] args) {

        Scanner scanner = new Scanner (System.in);

        System.out.println("***  ATEM MENU   ***");
        System.out.println("1. Check Balance");
        System.out.println("2. Withdraw");
        System.out.println("3. Deposit");
        System.out.println("0. Exit");

        System.out.println("Enter your choice");
        int choice = scanner.nextInt();

        //Modern switch expression: It returns a value that we store in "message"
        //-> means "if the choice matches,give the value"
        // No "break needed"

        String message = switch (choice) {
            case 1 -> "Check balance selected";
            case 2 -> "Withdraw selected";
            case 3 -> "Deposit selected";
            case 0 -> "Existing.... Thank you.";
            default -> "Invalid Option";
        };
        System.out.println(message);
        // CONDITION: repeat while the choice is NOT 0 (EXIT). When the user types 0, this becomes false and loop ends.
        scanner.close(); // close the scanner
    }






}
