package com.joysistvi.s08.discussion;

public class JumpStatement {
    public static void main(String[] args) {
        // print the first five even numbers
        int count = 0;

        for (int i = 2; i < 11; i++) {
            if (i % 2 != 0) {
                continue;
            }
            System.out.println(i);
            count++;

            if (count == 5) {
                break;
            }
        }




    }
}