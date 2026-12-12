package com.joysistvi.s14.discussion;

// Child / Sub Class
// IS-A Relationship
// tightly coupled / tight coupling
public class Cat extends Animal{

    private String furColor;

    public Cat(String name, int ageInMonths, String furColor) {
        super(name, ageInMonths);
        this.furColor = furColor;
    }

    public String getFurColor() {
        return furColor;
    }

    public void setFurColor(String furColor) {
        this.furColor = furColor;
    }

    public void scratch() {
        System.out.println(" is scratching the sofa.");
    }

    private void println(String x) {
        
    }

    @Override
    public String toString() {
        return "Type: Cat\n" +
                super.toString() + "\n" +
                "Fur Color: " + furColor;
    }
}