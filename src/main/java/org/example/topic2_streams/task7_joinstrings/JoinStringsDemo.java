package org.example.topic2_streams.task7_joinstrings;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class JoinStringsDemo {
    public void joinStrings() {
        List<String> list = List.of("red", "green", "blue", "yellow");
        System.out.println(list.stream()
                .collect(Collectors.joining(", ")));
    }

    public static void main(String[] args) {
        JoinStringsDemo joinStringsDemo = new JoinStringsDemo();
        joinStringsDemo.joinStrings();
    }
}
