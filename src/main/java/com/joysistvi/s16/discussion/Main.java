package com.joysistvi.s16.discussion;
public class Main {
    public static void main(String[] args) {
        // Left side CAN, right side RUNS.
        //Animal animal = new Animal("Generic Animal", 3);
        Cat cat = new Cat("Speed", 10, "White");
        Dog dog = new Dog("Bantay", 14, "Aspin");
        Cat.printName();
        Cat cat2 = cat;
        Dog dog2 = dog;
        System.out.println("----- makeSound() -----");

        dog.makeSound();
        cat.makeSound();

        System.out.println("\n----- eat() -----");
        dog.eat();
        cat.eat();


    }
}

// inheritance -> polymorphism(method overriding) -> abstraction (abstract class/interface)