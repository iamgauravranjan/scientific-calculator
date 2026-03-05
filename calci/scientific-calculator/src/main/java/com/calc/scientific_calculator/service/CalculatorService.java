package com.calc.scientific_calculator.service;

import org.springframework.stereotype.Service;

@Service
public class CalculatorService {

    public double calculate(double a, double b, String operation) {

        switch (operation) {

            case "add":
                return a + b;

            case "sub":
                return a - b;

            case "mul":
                return a * b;

            case "div":
                if (b == 0) {
                    throw new RuntimeException("Cannot divide by zero");
                }
                return a / b;

            case "pow":
                return Math.pow(a, b);

            case "sqrt":
                return Math.sqrt(a);

            case "sin":
                return Math.sin(Math.toRadians(a));

            case "cos":
                return Math.cos(Math.toRadians(a));

            case "tan":
                return Math.tan(Math.toRadians(a));

            default:
                throw new RuntimeException("Invalid operation");
        }
    }
}