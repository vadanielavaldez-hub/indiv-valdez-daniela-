package com.joysistvi.s16.discussion;
public class Dog extends Animal implements Pet, Swimmer{
    private String breed;

    public Dog(String name, int ageInMonths, String breed) {
        super(name, ageInMonths);
        this.breed = breed;
    }
    public String getBreed() {
        return breed;
    }
    public void setBreed(String breed) {
        this.breed = breed;
    }
    @Override
    public void play() {
        System.out.println(getName() + " plays fetch for " + MAX_PLAY_MINUTES + " minutes.");
    }
    @Override
    public void showAffection() {
        System.out.println(getName() + " wags its tail happily");
    }
    // child: default access modifier
    // parent: public access modifier

    // OVERRIDING: same name, same parameters, new body.
    @Override
    public void makeSound() {
        System.out.println(getName() + " says: Woof woof!");
    }
    @Override
    public void eat() {
        //super.eat(); // runs the parent's version first
        System.out.println(getName() + " especially loves dog food."); // then add the Dog part
    }
    @Override
    public void swim() {
        System.out.println(getName() + " swims up to " + MAX_SWIM_METERS + " meters in the river.");
    }
    @Override
    public String toString() {
        return "Type: Dog\n" +
                super.toString() + "\n" +
                "Breed: " + breed;
    }
}