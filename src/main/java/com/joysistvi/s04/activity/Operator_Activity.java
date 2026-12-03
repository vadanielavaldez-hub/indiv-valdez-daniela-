package com.joysistvi.s04.activity;

public class Operator_Activity {
    public static void main(String[] args) {
        int age = 20;
        boolean hasValidID = false;

        boolean isWeekend = false;
        boolean isHoliday = true;

        int score = 76;
        int num = 74;
        int num2 = 80;
        boolean canEnter = age >= 20 && hasValidID;
        boolean noClasses = isHoliday || isWeekend;
        String examResult = (score >= 75) ? "Passed" : "Failed";
        int largerNumber = (num > num2) ? num : num2;

        System.out.println("=========================================");
        System.out.println("    LOGICAL & TERNARY OPERATORS ACTIVITY ");
        System.out.println("=========================================");
        System.out.println("Allowed to enter event : " + canEnter);
        System.out.println("No classes today       : " + noClasses);
        System.out.println("Exam Result            : " + examResult);
        System.out.println("Larger Number          : " + largerNumber);
        System.out.println("=========================================");
    }
}
