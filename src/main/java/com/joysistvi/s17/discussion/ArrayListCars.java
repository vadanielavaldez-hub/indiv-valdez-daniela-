package com.joysistvi.s17.discussion;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class ArrayListCars {
    public static void main(String[] args) {
            //instantiate an arraylist
        List<String> cars = new ArrayList<>();
        cars.add("BMW");
        cars.add("Lighting Mcqueen");
        cars.add("Tesla");
        cars.add("Ferrari");
        cars.add("Porche");
        cars.add(1, "Ferrari");
        cars.set(4, "Isuzu");

        for(int i = 0; i < cars.size(); i++) {
            System.out.println(cars.get(i));
        }
        for(String car : cars) {
            System.out.println(car);
        }

        Collections.sort(cars);

        Collections.reverse(cars);

        Collections.shuffle(cars);

        cars.forEach(System.out::println);

    }
}
//crud
//create
//read
//update
//delete

// System.out.println(0);
//        System.out.println(cars);
//
//        cars.remove("Tesla");
//        cars.remove(0);
//
//        cars.removeAll(cars);
//        cars.clear();
//        System.out.println(cars);