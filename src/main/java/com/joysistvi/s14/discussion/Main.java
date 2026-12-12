package com.joysistvi.s14.discussion;


import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Cat cat = new Cat("Speed", 10, "White");
        Dog dog = new Dog("Bantay", 14, "Aspin");

        System.out.println("=== Cat ===");
        System.out.println(cat);
        cat.eat(); // INHERITED
        cat.makeSound(); // INHERITED
        cat.scratch(); // Cat's own method

        System.out.println("\n=== Dog ===");
        System.out.println(dog);
        dog.eat(); // INHERITED
        dog.makeSound(); // INHERITED
        dog.swim(); // Dog's own method

    }
}

// inheritance -> polymorphism(method overriding) -> abstraction (abstract class/interface)