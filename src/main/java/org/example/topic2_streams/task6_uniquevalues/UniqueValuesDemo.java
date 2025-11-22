package org.example.topic2_streams.task6_uniquevalues;

import java.util.ArrayList;
import java.util.List;

public class UniqueValuesDemo {
    public void uniqueValues(){
        List<Integer> list = List.of(1, 2, 3, 2, 4, 3, 5, 1);
        List<Integer> unique = list.stream()
                .distinct()
                .toList();
        System.out.println(unique);
    }

    public static void main(String[] args) {
        UniqueValuesDemo uniqueValuesDemo = new UniqueValuesDemo();
        uniqueValuesDemo.uniqueValues();
    }
}
