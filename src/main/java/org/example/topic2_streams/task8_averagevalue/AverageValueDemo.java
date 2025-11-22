package org.example.topic2_streams.task8_averagevalue;

import java.util.ArrayList;
import java.util.List;

public class AverageValueDemo {
    public void valuesAverage() {
        List<Integer> list = List.of(10, 20, 30, 40, 50);
        list.stream()
                .mapToInt(Integer::intValue) // или (i -> i)
                .average()
                .ifPresent(System.out::println);
    }

    public static void main(String[] args) {
        AverageValueDemo averageValueDemo = new AverageValueDemo();
        averageValueDemo.valuesAverage();
    }
}
