package org.example.topic2_streams.task2_maptosquare;

import java.util.ArrayList;
import java.util.List;

public class SquareNumbersDemo {
    public void doSquareNumbers() {
        List<Integer> numbers = new ArrayList<>();
        numbers.add(1);
        numbers.add(2);
        numbers.add(3);
        numbers.add(4);
        numbers.add(5);
        numbers.stream()
                .map(n -> n * n)
                .forEach(System.out::println);

    }

    public static void main(String[] args) {
        SquareNumbersDemo demo = new SquareNumbersDemo();
        demo.doSquareNumbers();
    }
}
