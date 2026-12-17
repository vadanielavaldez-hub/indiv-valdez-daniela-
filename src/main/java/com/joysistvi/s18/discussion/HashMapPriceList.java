package com.joysistvi.s18.discussion;

import java.util.HashMap;

public class HashMapPriceList {
    public static void main(String[] args) {
        HashMap<String, Double> priceList = new HashMap<>();
        priceList.put("Sandwich", 85.50);
        priceList.put("Coffee", 120.00);
        priceList.put("Bottle Water", 25.00);
        System.out.println(priceList.containsKey("Coffee"));
        System.out.println(priceList.get("Bottle Water"));


        // Using keySet() when you only need Keys
        for (String item : priceList.keySet()) {
            System.out.println("Product: " + item);
        }

        // Using values() when you only need values
        for (Double item : priceList.values()) {
            System.out.println("Product: " + item);
        }

        // Traversing a map using forEach() iwth a Lamda Expression
        priceList.forEach((item, price) -> {
            System.out.println(item + " : " + price);
        });

    }
}
