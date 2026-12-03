package com.joysistvi.s03.activity;

public class ExpenseCalculator_Activity {
    public static void main(String[] args) {

        // Declare and Initialize variables
        double income = 50000;
        double foodAllowance = 15000;
        double transportation = 2500;
        double rent = 4500;
        double utilityBill = 3500;
        // Calculate expense percentages
        double FoodPercentage = (foodAllowance / income) * 100;
        double transportationPercentage = (transportation / income) * 100;
        double rentPercentage = (rent / income) * 100;
        double utilityPercentage = (utilityBill / income) * 100;
        //Calculate total expenses and remaining balance
        double totalExpenses = foodAllowance + transportation + rent + utilityBill;
        double remainingBalance = income - totalExpenses;
        System.out.println("=========================================");
        System.out.println("      MONTHLY EXPENSE BREAKDOWN          ");
        System.out.println("=========================================");
        System.out.printf("Total Income      : %.2f%n", income);
        System.out.println("-----------------------------------------");
        System.out.printf("Food Allowance    : %.1f%%%n", FoodPercentage);
        System.out.printf("Transportation    : %.1f%%%n", transportationPercentage);
        System.out.printf("Rent              : %.1f%%%n", rentPercentage);
        System.out.printf("Utility Bill      : %.1f%%%n", utilityPercentage);
        System.out.println("-----------------------------------------");
        System.out.printf("Remaining Balance : %.2f%n", remainingBalance);
        System.out.println("=========================================");
    }

}
