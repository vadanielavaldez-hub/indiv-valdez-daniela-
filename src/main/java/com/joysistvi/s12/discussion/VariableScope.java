package com.joysistvi.s12.discussion;

import java.util.Scanner;

public class VariableScope {
    // Why use an instance variable?
    // Instance variables are used in OOP to represent the attributes of an object. Each object can store its own unique data.
    String name; // instance variable
    static int age = 10; // static variable // global variable
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        float grade = 100.0f; // local variable
        // Instantiation Syntax
        // ClassName objectName = new Constructor();
        VariableScope obj = new VariableScope();
        obj.name = "Winter";
        System.out.println(obj.name);

        System.out.println(age);
        //System.out.println(temp);
    }
    static void printAge(int x){
        float temp = 38.5f; // local variable
        VariableScope obj = new VariableScope();
        obj.name = "Fall";
        System.out.println(obj.name);
        System.out.println(age);
        //System.out.println(grade);
    }

    void blockScope() {
        int year = 2026;
        int age = 0;

        if (year == 2026) {
            age = 26;
        } else if (year == 2027) {
            age = 27;
        }

        System.out.println(age);


        for (int attempt = 0; attempt < 5; attempt++) {
            System.out.println(attempt);
        }


    }
    String fname;
    void a(){} // instance method
    static void b(){} // static method

    void c(){
        a();
        System.out.println(this.fname);
    }
            // instance method vs static method
    /*
        Compilation Error
        Runtime Exception
     */


}