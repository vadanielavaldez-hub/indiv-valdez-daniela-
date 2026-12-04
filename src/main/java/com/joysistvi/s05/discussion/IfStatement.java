package com.joysistvi.s05.discussion;

public class IfStatement {
    public static void main(String[] args) {
        // simple if
        // Find the Maximum of the two numbers
        int num = 50, num2 = 51;
        int x = 0;
        if (num > num2) {
            x = num;
        } else {
            x = num2;
        }
        System.out.println(x);

        // Program that identifies if the grades equivalet remarks of a grade
        int grade = 95;
        String remark = "";
        if (grade >= 90 && grade <= 100) { // 90 - 100
            remark = "A";
        } else if (grade >= 95 && grade <= 89){ // 80 - 89
            remark = "B";
        } else if (grade >= 75 && grade <= 79) { // 75 - 79
            remark = "C";
        } else {
            remark = "F"; // 74 below
        }
        System.out.println("Remark: " + remark);
    }





}
