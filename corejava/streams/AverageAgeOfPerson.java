package org.example.corejava.streams;

import org.example.corejava.util.Person;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.OptionalDouble;

public class AverageAgeOfPerson {
    public static void main(String[] args) {
        List<Person> list  = Arrays.asList(new Person(1,"dev",20),
                new Person(2,"raj",55),
                new Person(5,"ram",32),
                new Person(6,"vijay",40));

        //heighest age of person
        int max = list.stream().mapToInt(Person::getAge).max().orElseThrow();
        OptionalDouble avg= list.stream().mapToInt(Person::getAge).average();

        System.out.println(max+"  "+avg);
    }
}
