package com.joysistvi.s17.discussion;

public class Main {

    //enum inside the class
    enum Role {
        TRAINEE,
        TRAINER,
        ADMIN,
    }
    public static void main(String[] args) {
        //invoke an enum values

        //loop through an enum
   // Role role = Role.TRAINEE;
        for (Role role : Role.values()) {
            System.out.println(role);
        }






    }
}


// //System.out.println(Day.MONDAY);
//
//        int role = 3;
//        if (role == 1) {
//            System.out.println(Role.TRAINEE);
//        }else if (role == 2) {
//            System.out.println(Role.ADMIN);
//        }else if (role == 3) {
//            System.out.println(Role.TRAINER);
//        }else {
//            System.out.println("Invalid credential.");
//        }
//        switch (role) {
//            case 1:
//                System.out.println(Role.TRAINEE);
//            case 2:
//                System.out.println(Role.TRAINER);
//                System.out.println("Trainer/Trainee Dashboard");
//                break;
//        }