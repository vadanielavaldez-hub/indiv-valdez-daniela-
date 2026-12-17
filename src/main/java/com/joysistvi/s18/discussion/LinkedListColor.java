package com.joysistvi.s18.discussion;

import java.util.LinkedList;

public class LinkedListColor {
    public static void main(String[] args) {
        LinkedList<String> colors = new LinkedList<>();

        colors.add("Yellow");
        colors.add("Blue");
        colors.add("Red");
        colors.add("Green");
        colors.add("White");
        colors.add("Pink");

        colors.addFirst("Black");
        colors.addLast("Violet");
        colors.removeFirst();
        colors.removeLast();
        String firstColor = colors.getFirst();
        String lastColor = colors.getFirst();


        colors.forEach(System.out::println);
        //colors.forEach((color) -> System.out.println(color));
        //lamba


        //colors.contains();
        System.out.println(firstColor);
        System.out.println(lastColor);

       /*
            Use an ArrayList when you need frequent reading/searching by position and rarely modify the middle of the list
            Use a LinkedList when you need frequent additions/deletions
         */



    }
}