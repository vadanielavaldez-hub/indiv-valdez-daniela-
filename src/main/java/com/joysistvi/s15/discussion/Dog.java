package com.joysistvi.s15.discussion;

public class Dog extends Animal{

    private String breed;

    public Dog(String name, int ageInMonths, String breed) {
        super(name, String.valueOf(ageInMonths));
        this.breed = breed;
    }
    //overriding same,same parameters, new body
    public void makeSound(){
        System.out.println("says arf arf");
    }
    public void swim() {
        System.out.println("Dog can swim");
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    @Override
    public String toString() {
        return "Type: Dog\n" +
                super.toString() + "\n" +
                "Breed: " + breed;
    }
}