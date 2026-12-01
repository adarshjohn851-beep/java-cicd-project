package com.example;

public class App {

    public double add(double a, double b) {
        return a + b;
    }

    public double subtract(double a, double b) {
        return a - b;
    }

    public double multiply(double a, double b) {
        return a * b;
    }

    public double divide(double a, double b) {
        if (b == 0) {
            throw new IllegalArgumentException("Division by zero is not allowed.");
        }
        return a / b;
    }

    public static void main(String[] args) {
        App calculator = new App();
        System.out.println("Add (10 + 5): " + calculator.add(10, 5));
        System.out.println("Subtract (10 - 5): " + calculator.subtract(10, 5));
        System.out.println("Multiply (10 * 5): " + calculator.multiply(10, 5));
        System.out.println("Divide (10 / 5): " + calculator.divide(10, 5));
    }
}