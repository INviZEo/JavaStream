package org.example.topic2_streams.task1_filterperson;

import org.example.topic2_streams.task10_personsort.Person;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class PersonFilterDemo {
    public void filter() {
        List<Person> people = new ArrayList<>();
        people.add(new Person("James", 22));
        people.add(new Person("Kirill", 33));
        people.add(new Person("Nick", 19));
        people.add(new Person("Jack", 13));
        people.add(new Person("Dava", 42));
        people.stream()
                .filter(p -> p.getAge() > 30)
                .toList()
                .forEach(System.out::println);
    }

    public static void main(String[] args) {
        PersonFilterDemo personFilterDemo = new PersonFilterDemo();
        personFilterDemo.filter();
    }
}
