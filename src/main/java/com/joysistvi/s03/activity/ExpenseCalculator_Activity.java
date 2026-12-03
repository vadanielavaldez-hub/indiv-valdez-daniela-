package com.joysistvi.s03.activity;

public class ExpenseCalculator_Activity {
    double income = 50000;
    double foodAllowance = 15000;
    double transportation = 2500;
    double rent = 4500;
    double utilityBill = 3500;
    double FoodPercentage = (foodAllowance / income) * 100;
    double totalExpenses = foodAllowance + transportation + rent + utilityBill;
    double remainingBalance = income - totalExpenses;



}
