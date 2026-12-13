package com.joysistvi.s15.discussion;

//parent /super class

public class Animal {
   private String name;
    private String ageInMonth;

    public Animal(String name, String ageInMonth) {
        this.name = name;
        this.ageInMonth = ageInMonth;
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAgeInMonths() {
        return ageInMonth;
    }

    public void setAgeInMonths(String ageInMonths) {
        this.ageInMonth = ageInMonths;
    }

    public void eat() {
        System.out.println(name + " is eating.");
    }

    public void makeSound() {
        System.out.println(name + " makes a sound.");
    }

    @Override
    public String toString() {
        return "Name: " + name + '\n' +
                "Age In Months: " + ageInMonth;
    }
}
//
//    private String name;
//    private int ageInMonths;
//
//    public Animal(String name, int ageInMonths) {
//        this.name = name;
//        this.ageInMonths = ageInMonths;
//    }
//
//    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public int getAgeInMonths() {
//        return ageInMonths;
//    }
//
//    public void setAgeInMonths(int ageInMonths) {
//        this.ageInMonths = ageInMonths;
//    }
//
//    public void eat() {
//        System.out.println(name + " is eating.");
//    }
//
//    public void makeSound() {
//        System.out.println(name + " makes a sound.");
//    }
//
//    @Override
//    public String toString() {
//        return "Name: " + name + '\n' +
//                "Age In Months: " + ageInMonths;
//