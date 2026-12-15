package com.joysistvi.s17.activity;

import java.util.ArrayList;
import java.util.Scanner;

public class TodoManager {
    static Scanner scanner = new Scanner(System.in);
    static ArrayList<String> tasks = new ArrayList<>();

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            showMenu();
            int choice = getInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    addTask();
                    break;
                case 2:
                    viewTasks();
                    break;
                case 3:
                    updateTask();
                    break;
                case 4:
                    removeTask();
                    break;
                case 5:
                    clearTasks();
                    break;
                case 0:
                    System.out.println("Exiting TodoManager. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }
    }

    public static int getInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid Input. Please enter a number.");
            }
        }
    }

    public static void showMenu() {
        System.out.println("====== Todo Manager Menu =====");
        System.out.println("1. Add a task");
        System.out.println("2. View all tasks");
        System.out.println("3. Update a task");
        System.out.println("4. Remove a task");
        System.out.println("5. Clear all tasks");
        System.out.println("0. Exit");
    }

    public static void addTask() {
        System.out.print("Enter task: ");
        String task = scanner.nextLine().trim();
        tasks.add(task);
        System.out.println("Task added.");
    }

    public static void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks yet.");
            return;
        }

        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i));
        }
    }

    public static void updateTask() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks yet.");
            return;
        }

        int taskNumber = getInput("Enter task number to update: ");
        int index = taskNumber - 1;

        if (index < 0 || index >= tasks.size()) {
            System.out.println("Invalid task number.");
            return;
        }

        System.out.print("Enter new task: ");
        String updatedTask = scanner.nextLine().trim();
        tasks.set(index, updatedTask);
        System.out.println("Task updated.");
    }

    public static void removeTask() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks yet.");
            return;
        }

        int taskNumber = getInput("Enter task number to remove: ");
        int index = taskNumber - 1;

        if (index < 0 || index >= tasks.size()) {
            System.out.println("Invalid task number.");
            return;
        }

        tasks.remove(index);
        System.out.println("Task removed.");
    }

    public static void clearTasks() {
        tasks.clear();
        System.out.println("All tasks cleared.");
    }
}