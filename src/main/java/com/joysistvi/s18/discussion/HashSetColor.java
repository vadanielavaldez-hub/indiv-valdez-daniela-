package com.joysistvi.s18.discussion;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class HashSetColor {
    public static void main(String[] args) {
        Set<String> colors = new HashSet<>();

        colors.add("Yellow");
        colors.add("Blue");
        colors.add("Red");
        colors.add("Green");
        colors.add("White");
        colors.add("Pink");
        colors.add("Black");

        for (String color : colors) {
            System.out.println(color);
        }

     //   colors.forEach(System.out::println);

      //  if (colors.contains("Black")) {
       //     System.out.println("Set has a color Black");
     //   }

        //get the iterator from the collections
        Iterator<String> color = colors.iterator();

        //loop while there is still the next item
        while (color.hasNext()) {

            //retrieve the next item and move to the pointer forad
            String currentColor = color.next();
            System.out.println(currentColor);
        }

        //Best used for removing duplicate and fast existing elements
    }
}
