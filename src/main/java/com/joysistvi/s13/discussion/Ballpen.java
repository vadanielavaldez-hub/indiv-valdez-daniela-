package com.joysistvi.s13.discussion;

public class Ballpen {
    private String brand;
    private String color;
    private double pointSize;
    private double weightInGrams;

    // setter method for brand
    public Ballpen(String brand, String color, double pointSize, double weightInGrams) {
        this.brand = brand;
        this.color = color;
        this.pointSize = pointSize;
        this.weightInGrams = weightInGrams;
    }

    public Ballpen(String brand, String color, double pointSize) {
        this.brand = brand;
        this.color = color;
        this.pointSize = pointSize;
    }


    public Ballpen(String brand, String color) {
        this.brand = brand;
        this.color = color;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public double getPointSize() {
        return pointSize;
    }

    public void setPointSize(double pointSize) {
        this.pointSize = pointSize;
    }

    public double getWeightInGrams() {
        return weightInGrams;
    }

    public void setWeightInGrams(double weightInGrams) {
        this.weightInGrams = weightInGrams;
    }

    // Human-readable string representation of an object
    @Override
    public String toString() {
        return "Brand: " + brand + "\n"
                + "Color: " + color + "\n"
                + "Point Size: " + pointSize + "\n"
                + "Weight in Grams: " + weightInGrams;
    }

}
