package org.example.topic1_lambdaexpressions.task3_arraysort;

import java.util.Arrays;

public class LambdaArraySortDemo {
    public static void main(String[] args) {
        String[] arr = {"Java", "Lambda", "Stream", "API"};
        Arrays.sort(arr, (s1, s2) -> s1.length() - s2.length());
        System.out.println(Arrays.toString(arr));
    }
}
