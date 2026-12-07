package com.joysistvi.s10.activity;

import java.util.Arrays;

public class StringMethods_Activity {
    public static void main(String[] args) {
        String message = "Welcome to Java Programming";

        // 1. Checks if the string contains the word "Java"
        boolean hasJava = message.contains("Java");
        System.out.println("contains(): " + hasJava);

        // 2. Checks if the string ends with "Programming"
        boolean endsWithProg = message.endsWith("Programming");
        System.out.println("endsWith(): " + endsWithProg);

        // 3. Checks if the string starts with "Welcome"
        boolean startsWithWel = message.startsWith("Welcome");
        System.out.println("startsWith(): " + startsWithWel);

        // 4. Finds the starting index (0-based) of "Java"
        int javaIndex = message.indexOf("Java");
        System.out.println("indexOf(): " + javaIndex);

        // 5. Removes leading and trailing spaces around the string
        String paddedText = "   Hello Java World   ";
        String trimmedText = paddedText.trim();
        System.out.println("trim(): " + trimmedText);

        // 6. Replaces "Java" with "String"
        String replacedText = message.replace("Java", "String");
        System.out.println("replace(): " + replacedText);

        // 7. Converts "Code" into a char array and formats it with brackets using Arrays.toString()
        char[] letters = "Code".toCharArray();
        System.out.println("toCharArray(): " + Arrays.toString(letters));

        // 8. Converts an integer (2026) into a String
        int year = 2026;
        String yearText = String.valueOf(year);
        System.out.println("valueOf(): " + yearText);
    }
}