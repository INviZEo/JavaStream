package org.example.topic2_streams.task9_persontomap;

import org.example.topic2_streams.task10_personsort.Person;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class PersonToMapDemo {
    public void toMap() {
        List<Person> list = new ArrayList<>();
        list.add(new Person("James", 19));
        list.add(new Person("Karla", 22));
        list.add(new Person("Dave", 39));
        list.add(new Person("Gray", 41));
        Map<String, Integer> nameToAgeMap = list.stream()
                .collect(Collectors.toMap(Person::getName, Person::getAge));
        System.out.println(nameToAgeMap);
    }

    public static void main(String[] args) {
        PersonToMapDemo demo = new PersonToMapDemo();
        demo.toMap();
    }
}
