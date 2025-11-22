package org.example.topic1_lambdaexpressions.task4_filter;

import java.util.ArrayList;
import java.util.List;

public class ArrayFilterDemo {
    public static <T> List<T> filterArray(T[] array, MyPredicate<T> predicate) {
        List<T> list = new ArrayList<>();
        for (T t : array) {
            if (predicate.test(t)) {
                list.add(t);
            }
        }
        return list;
    }

    public static void main(String[] args) {
        Integer[] nums = {5, 12, 7, 20, 3};
        System.out.println(filterArray(nums, (x -> x > 10)));
    }
}
