package com.joysistvi.s12.discussion;

public class Main {
    public static void main(String[] args) {
        Laptop laptop = new Laptop(); //instantiating an object on laptop
        laptop.brand = "HP";
        laptop.color = "Black";
        laptop.cpu = "i5";
        laptop.ramInGB = 8;
        laptop.weightInKg = 1.2f;

        laptop.browse();
        laptop.editVideo();
        laptop.watchMovie();
        laptop.playGames();
        laptop.storeFiles();

        Laptop laptop2 = new Laptop();
        laptop2.brand = "Samsung";
        laptop2.color = "Gray";
        laptop2.cpu = "Ryzen 7";
        laptop2.weightInKg = 1.5f;
        laptop2.ramInGB = 16;

        laptop2.storeFiles();
        laptop2.playGames();
        laptop2.editVideo();

        Laptop laptop3 = new Laptop();
        laptop3.brand = "Apple";
        laptop3.color = "White";
        laptop3.cpu = "i9";
        laptop.ramInGB = 32;

        laptop3.browse();
        laptop3.editVideo();
        laptop3.playGames();


    }
}
