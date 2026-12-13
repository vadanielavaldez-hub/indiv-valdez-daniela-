package com.joysistvi.s15.discussion;

public class JumpFunction {
    public static void main(String[] args) {
        JumpFunction function = new JumpFunction();
        function.jump();
    }
    public void jump() {
        System.out.println("Normal Jump");
    }
    public void jump(int noOfJump) {
        System.out.println("Jump " + noOfJump + "x");
    }
    public void jump(double spin) {
        System.out.println("Jump with " + spin + " spin(s)");
    }
    public void jump(int noOfJump, double height) {
        System.out.println("Jump " + noOfJump + "x at " + height + "meter(s) high.");
    }
    public void jump(double height, int noOfJump) {
        System.out.println("Jump at " + height + "meter(s) high, repeated " + noOfJump + "x");
    }
    public void jump(int noOfJump, double height, long spin) {
        System.out.println("Jump " + noOfJump + "x at " + height + "meter(s) high with " + spin + "spin(s)");
    }
    public void jump(int noOfJump, double height, long spin, String direction) {
        System.out.println("Jump " + noOfJump + "x at " + height + "meter(s) high with " + spin + "spin(s) facing " + direction);

    }

    /*                  Method Overloading              Method Overriding
     Also called:       Compile-time Polymorphism       Runtime Polymorphism
     Who chooses:       The compiler                    The JVM
     When:              Before the program runs         While the program runs
     Chosen based on:   The argument passed             The actual object type
     Parameters:        Must be different               Must be the same
     Where:             Same class                      Parent and child class
     */

}