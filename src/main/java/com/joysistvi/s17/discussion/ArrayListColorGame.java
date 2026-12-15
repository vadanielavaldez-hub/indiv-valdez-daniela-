package com.joysistvi.s17.discussion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ArrayListColorGame {
    public static void main(String[] args) {
        List<String> dice = new ArrayList<>();
        System.out.println("===Color Game===");

        dice.add("Yellow");
        dice.add("Blue");
        dice.add("Green");
        dice.add("White");
        dice.add("Pink");
        dice.add("Red");

        Collections.shuffle(dice);
        System.out.println(dice.get(0));
        //dice 1, dice 2, dice 3

        List<String> dice2 = new ArrayList<>();

        dice2.addAll(dice);
        Collections.shuffle(dice2);

        System.out.println(dice2.get(0));

        List<String> dice3 = new ArrayList<>(dice);

        for (int i = 0; i < 3; i++) {
            Collections.shuffle(dice3);
            System.out.println(dice3.get(0));
        }


    }
}
