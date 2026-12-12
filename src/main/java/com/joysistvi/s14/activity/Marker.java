package com.joysistvi.s14.activity;

public class Marker extends Pen {
    private boolean permanent;

    public Marker(String brand, String color, double weightInGrams, boolean permanent) {
        super(brand, color, weightInGrams);
        this.permanent = permanent;
    }

    public boolean isPermanent() {
        return permanent;
    }

    public void setPermanent(boolean permanent) {
        this.permanent = permanent;
    }

    @Override
    public void write() {
        System.out.println("Writing boldly with a marker.");
    }

    @Override
    public String toString() {
        String permanentLabel = permanent ? "Yes" : "No";
        return "Type: Marker\n"
                + super.toString() + "\n"
                + "Permanent: " + permanentLabel;
    }
}