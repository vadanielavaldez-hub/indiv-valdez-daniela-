package com.joysistvi.s17.discussion;

import java.util.ArrayList;
import java.util.List;

public class ArrayListStudent {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();

        students.add(new Student(56601,"Gab", "BSA", 3));
        students.add(new Student(56603,"Dani", "BSA", 3));
        students.add(new Student(56604,"Gabbyy", "BSA", 3));

        students.forEach(System.out::println);



    }
}
