package com.joysistvi.s14.discussion;

//parent /super class

public class Animal {
   private String name;
    private int ageInMonth;

    public Animal(String name, int ageInMonth) {
        this.name = name;
        this.ageInMonth = ageInMonth;
    }

    void eat(){
        System.out.println(name + "is eating.");
    }
    void makeSound(){
        System.out.println(name + "makes a sound.");


    }
}
