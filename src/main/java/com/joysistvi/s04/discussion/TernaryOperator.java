package com.joysistvi.s04.discussion;

public class TernaryOperator {
    public static void main(String[] args) {
        //syntax ternary operator
        // (condition) ? true block  : false block;

        // Find the Maximum of two numbers
        int num = 12, num2 = 24;
        int max = (num > num2) ? num : num2;
        System.out.println(max);

        // Identify if the number is positive or negative
        int x = 10;
        String result = (x > 0) ? "Positive" : "Negative";
        System.out.println(result + " Number");

    }
}
