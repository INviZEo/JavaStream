package org.example.topic2_streams.task5_minstring;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class MinStringDemo {
    public void min() {
        List<String> list = List.of("elephant", "cat", "hippopotamus", "dog", "lion");
        list.stream()
                .min(Comparator.comparing(String::length))
                .ifPresent(System.out::println);
    }

    public static void main(String[] args) {
        MinStringDemo demo = new MinStringDemo();
        demo.min();
    }
}
