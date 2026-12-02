package com.joysistvi.s03.discussion;

public class DataType {
    public static void main(String[] args) {
        boolean isActive = false;
        char middleInitial = 'L';
        byte num = 100;
        short num2 = 200;
        int num3 = 10_000_000;
        long num4 = 10_000_0000000L;
        float price = 10.56789F;
        double price2 = 69.494377397473;
        String firstname = "Daniela";
        String lastname = "Valdez";

        System.out.println(isActive);
        // Expected Output: Valdez, Daniela L.
        System.out.println (lastname + " , " + firstname + " " + middleInitial + '.');

        // concatenation -> is the process of joining two or more strings together

    }
}

