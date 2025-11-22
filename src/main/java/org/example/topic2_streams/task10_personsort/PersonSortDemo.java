package org.example.topic2_streams.task10_personsort;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class PersonSortDemo {
    public void sort() {
        List<Person> people = new ArrayList<>();
        people.add(new Person("Nick", 19));
        people.add(new Person("Jack", 13));
        people.add(new Person("James", 22));
        people.stream()
                .sorted(Comparator.comparing(Person::getAge)
                .thenComparing(Person::getName))
                .forEach(System.out::println);
    }

    public static void main(String[] args) {
        PersonSortDemo personSortDemo = new PersonSortDemo();
        personSortDemo.sort();
    }
}
