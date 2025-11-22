package org.example.topic2_streams.task3_groupwords;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupWordsDemo {
    public void group() {
        List<String> list = List.of("apple", "ant", "banana",
                "berry", "cherry", "carrot");
        Map<Character, List<String>> rsl = list.stream()
                .collect(Collectors.groupingBy(w -> w.charAt(0)));

        rsl.forEach((k, v)->
            System.out.println(k + " -> " + v));
    }
    public static void main(String[] args) {
        GroupWordsDemo demo = new GroupWordsDemo();
        demo.group();
    }
}
