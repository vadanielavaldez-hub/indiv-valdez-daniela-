package com.joysistvi.s11.discussion;

import java.util.Scanner;

public class MethodReturnType {

    // Situation:                                   Use
    // Display menu, header, or receipt             void
    // Print a message                              void
    // Compute a value                              return int
    // Check a condition (isEven)                   return boolean
    // Check & get remark                           return String


    public static void main(String[] args) {
        // The menu code is written ONCE and reused every time it is called
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter grade: ");
        int grade = scanner.nextInt();
        String remark = getRemark(grade); // store the returned value, then display it

        System.out.println("Grade: " + grade);
        System.out.println("Remark: " + remark);
    }

    static String getRemark(int grade) {
        String remark = "";

        if (grade >= 90) { // 90 - 100
            remark = "A";
        } else if (grade >= 80){ // 80 - 89
            remark = "B";
        } else if (grade >= 75) { // 75 - 79
            remark = "C";
        } else {
            remark = "F"; // 74 below
        }

        return remark;
    }

    // boolean return type: the method gives back true or false
    static boolean isEven(int num) {
        // num % 2 == 0 is already true of false, so we can return it directly
        return num % 2 == 0;
    }

    static void displayAccess(){
        String role = "ADMIN";
        if (role.equalsIgnoreCase("ADMIN")){
            System.out.println("Full access: manage users and activities");
        } else {
            System.out.println("Limited access only.");
        }
    }

    static String getAccess() {
        String role = "";
        if (role.equalsIgnoreCase("ADMIN")){
            return "Full access: manage users and activities";
        } else {
            return "Limited access only.";
        }
    }

    static void displayMenu() {
        System.out.println("*** ATM MENU ***");
        System.out.println("1. Check Balance");
        System.out.println("2. Withdraw");
        System.out.println("3. Deposit");
        System.out.println("0. Exit");
    }

    static void displayReceipt(String buyer, double amount) {
        System.out.println("===========================");
        System.out.println("         RECEIPT           ");
        System.out.println("===========================");
        System.out.println("Buyer: " + buyer);
        System.out.println("Amount: " + amount);
        String access = getAccess();
        System.out.println("Access: " + access);
        System.out.println("===========================");
    }

    static void switchMenu(){
        displayMenu();
        //int choice = scanner.nextInt();
    }
}