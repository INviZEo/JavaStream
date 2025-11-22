package org.example.topic2_streams.task4_countevennumbers;

import java.util.ArrayList;
import java.util.List;

public class CountEvenNumbersDemo {
    public void count() {
        List<Integer> list = List.of(10, 15, 20, 25, 30, 35);
        System.out.println(list.stream()
                .filter(n -> n % 2 == 0)
                .count());
    }

    public static void main(String[] args) {
        CountEvenNumbersDemo demo = new CountEvenNumbersDemo();
        demo.count();
    }
}
