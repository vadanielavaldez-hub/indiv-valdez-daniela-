package com.joysistvi.s11.activity;

public class MathMethods_Activity {
    public static void main(String[] args) {
        // 1. Absolute value and turn the negative to positive of -54 -> 54
        int absResult = Math.abs(-54);
        System.out.println("Math.abs(): " + absResult);

        // 2. It finds the highest value between two numbers
        int maxResult = Math.max(120, 75);
        System.out.println("Math.max(): " + maxResult);

        // 3. It finds the smallest value between two numbers
        int minResult = Math.min(35, 18);
        System.out.println("Math.min(): " + minResult);

        // 4. 5 raised to the 3rd power (5 x 5 x 5) -> 125.0
        double powResult = Math.pow(5, 3);
        System.out.println("Math.pow(): " + powResult);

        // 5. To find Square root
        double sqrtResult = Math.sqrt(225);
        System.out.println("Math.sqrt(): " + sqrtResult);

        // 6. Use to round decimal number to its nearest whole number
        long roundResult = Math.round(8.4);
        System.out.println("Math.round(): " + roundResult);

        // 7. Ceil is used to round 7.2 up to the next whole number -> 8.0
        double ceilResult = Math.ceil(7.2);
        System.out.println("Math.ceil(): " + ceilResult);

        // 8. Round 11.9 down to the whole number below -> 11.0
        double floorResult = Math.floor(11.9);
        System.out.println("Math.floor(): " + floorResult);

        // 9. Random numbers double from 0.0 but not included 1.0.
        double randomResult = Math.random();
        System.out.println("Math.random(): " + randomResult);

        // 10. Euler's number e raised to power 1 (e^1)
        double expResult = Math.exp(1);
        System.out.println("Math.exp(): " + expResult);
    }
}