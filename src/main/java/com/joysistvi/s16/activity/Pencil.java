package com.joysistvi.s16.activity;

public class Pencil extends Pen implements Refillable {
    private String hardness;

    public Pencil(String brand, String color, double weightInGrams, String hardness) {
        super(brand, color, weightInGrams);
        this.hardness = hardness;
    }

    public String getHardness() {
        return hardness;
    }

    public void setHardness(String hardness) {
        this.hardness = hardness;
    }

    @Override
    public void write() {
        System.out.println("Writing with a pencil.");
    }

    @Override
    public void refill() {
        System.out.println("Replacing the pencil lead.");
    }

    @Override
    public void prepareToWrite() {
        System.out.println("Sharpening the pencil.");
    }

    @Override
    public String toString() {
        return "Type: Pencil\n"
                + super.toString() + "\n"
                + "Hardness: " + hardness;
    }
}