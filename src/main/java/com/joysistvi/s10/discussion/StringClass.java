package com.joysistvi.s10.discussion;

import java.util.Scanner;

public class StringClass {
    // RBAC -> Role Based Access Control
    //Program that identifies the access level of a role typed by the user
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter role (ADMIN/TRAINER/TRAINEE)");
        String role = scanner.nextLine().trim();

        // toUpperCase() converts the input to ALL CAPS first

        String access;
        if (role.equalsIgnoreCase("ADMIN")) {
            access = "Full access: manage users and activity";
        } else if (role.equalsIgnoreCase("TRAINER")) {
            access = "Can record activities";
        } else if (role.equalsIgnoreCase("TRAINEE")) {
            access = "Can view own submitted activity and check result";
        } else {
            access = "No access. Login first.";
        }
        System.out.println(access);


    }
}


//  String access = switch (role.toUpperCase()) {
//            case "ADMIN" -> "Full access: manage users and activity";
//            case "TRAINER" -> "Can record activities";
//            case "TRAINEE" -> "Can view own submitted activity and check results";
//            default -> "No access";
//        };
//        System.out.println(access);
//        scanner.close();

//String middleName = "Leonardo";
//        char middleInitial = middleName.charAt(0);
//        // System.out.println(middleInitial);
//        // method chaining
//       // System.out.println("Enter Y to proceed");
//
//        System.out.println(middleName.length());
//        System.out.println(middleName.toUpperCase());
//        System.out.println(middleName.toLowerCase());