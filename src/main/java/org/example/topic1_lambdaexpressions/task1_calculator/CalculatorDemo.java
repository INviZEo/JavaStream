package org.example.topic1_lambdaexpressions.task1_calculator;

public class CalculatorDemo {
    public static void main(String[] args) {
        Calculator calculator = (a, b) -> a + b;
        System.out.println(calculator.operate(17, 1));
    }
}
