package com.joysistvi.s02.activity;

public class DataType_Activity {
    public static void main(String[] args) {
        String studentName = "Daniela Valdez";
        char section = 'A';
        byte studentAge = 25;
        short yearLevel = 2;
        int enrollmentCount = 2000;
        long worldPopulation = 8000000000L;
        float bodyTemperature = 36.6f;
        double exactPi = 4.14159265359;
        boolean isJavaFun = true;

        System.out.println("=========================================");
        System.out.println("       JAVA DATA TYPES ACTIVITY          ");
        System.out.println("=========================================");
        System.out.println("Student Name (String)   : " + studentName);
        System.out.println("Section (char)          : " + section);
        System.out.println("Student Age (byte)      : " + studentAge);
        System.out.println("Year Level (short)      : " + yearLevel);
        System.out.println("Enrollment Count (int)  : " + enrollmentCount);
        System.out.println("World Population (long) : " + worldPopulation);
        System.out.println("Body Temperature (float): " + bodyTemperature + " \u00B0C");
        System.out.println("Exact Pi (double)       : " + exactPi);
        System.out.println("Is Java Fun? (boolean)  : " + isJavaFun);
        System.out.println("=========================================");
    }
}