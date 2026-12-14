package com.joysistvi.s16.discussion;
// Parent / Super Class
public abstract class Animal {
    private String name;
    private int ageInMonths;

    public Animal(String name, int ageInMonths) {
        this.name = name;
        this.ageInMonths = ageInMonths;
    }

    static void printName() {}
    final void greet() {}

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAgeInMonths() {
        return ageInMonths;
    }

    public void setAgeInMonths(int ageInMonths) {
        this.ageInMonths = ageInMonths;
    }

    public abstract void eat(); // abstract method

    // The parent's version: generic and boring.
    public abstract void makeSound(); // abstract method

    public void move(){ // non-abstract method
        System.out.println("Moving...");
    }

    @Override
    public String toString() {
        return "Name: " + name + '\n' +
                "Age In Months: " + ageInMonths;
    }
}

// non-access modifiers: static, final, abstract

/*
    Abstract = IS, Interface = Can
    A Dog IS an Animal, A Dog Can Swim
 */