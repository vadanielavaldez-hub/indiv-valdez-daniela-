package com.joysistvi.s15.discussion;


public class Main {

    public static void main(String[] args) {
        Animal animal = new Animal("Generic Animal", "3");
        Cat cat = new Cat("Speed", 10, "White");
        Dog dog = new Dog("Bantay", 14, "Aspin");

        System.out.println("------makeSound()-----");
        animal.makeSound();
        dog.makeSound();
        cat.makeSound();


    }
}


// inheritance -> polymorphism(method overriding) -> abstraction (abstract class/interface)
// System.out.println("=== Cat ===");
//        System.out.println(cat);
//        cat.eat(); // INHERITED
//        cat.makeSound(); // INHERITED
//        cat.scratch(); // Cat's own method
//
//        System.out.println("\n=== Dog ===");
//        System.out.println(dog);
//        dog.eat(); // INHERITED
//        dog.makeSound(); // INHERITED
//        dog.swim(); // Dog's own method