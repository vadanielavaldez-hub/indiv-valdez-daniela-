package com.joysistvi.s16.discussion;

// Child / Sub Class
// IS-A Relationship
// tightly coupled / tight coupling
public class Cat extends Animal implements Pet{

    private String furColor;

    public Cat(String name, int ageInMonths, String furColor) {
        super(name, ageInMonths);
        this.furColor = furColor;
    }
    public void setFurColor(String furColor) {
        this.furColor = furColor;
    }
    public void scratch() {
        System.out.println(getName() + " is scratching the sofa.");
    }
    @Override
    public void move() {
        System.out.println(getName() + " is moving");
    }
    // Specific method of Cat Class
    public String getFurColor() {
        return furColor;
    }
    @Override
    public void eat() {
        System.out.println(getName() +  " specially loves cat food");
    }
    @Override
    public void play() {
        System.out.println(getName() + " chases a ball of yarn for " + MAX_PLAY_MINUTES + " minutes.");
    }
    @Override
    public void showAffection() {
        System.out.println(getName() + " purrs and rubs against you.");
    }
    @Override
    public void makeSound() {
        System.out.println(getName() + " says: Meow meow!");
    }
    @Override
    public String toString() {
        return "Type: Cat\n" +
                super.toString() + "\n" +
                "Fur Color: " + furColor;
    }

}