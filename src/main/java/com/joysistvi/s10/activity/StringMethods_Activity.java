package com.joysistvi.s10.activity;

import java.util.Arrays;

public class StringMethods_Activity {
    public static void main(String[] args) {
        String message = "I love learning programming";

        boolean hasProgramming = message.contains("programming");
        System.out.println("contains(): " + hasProgramming);

        boolean endsWithProg = message.endsWith("programming");
        System.out.println("endsWith(): " + endsWithProg);

        boolean startsWithILove = message.startsWith("I love");
        System.out.println("startsWith(): " + startsWithILove);

        int progIndex = message.indexOf("programming");
        System.out.println("indexOf(): " + progIndex);

        String paddedText = "   Hello Java World   ";
        String trimmedText = paddedText.trim();
        System.out.println("trim(): " + trimmedText);

        String replacedText = message.replace("programming", "Java");
        System.out.println("replace(): " + replacedText);

        char[] letters = "HELLO".toCharArray();
        System.out.println("toCharArray(): " + Arrays.toString(letters));



        int year = 2026;
        String yearText = String.valueOf(year);
        System.out.println("valueOf(): " + yearText);
    }
}