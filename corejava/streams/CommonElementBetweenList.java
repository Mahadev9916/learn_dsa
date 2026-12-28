package org.example.corejava.streams;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;

public class CommonElementBetweenList {
    public static void main(String[] args) {
        List<String> yesterday = List.of("asha", "ravi", "meera", "karan", "neha");
        List<String> today = List.of("ravi", "neha", "vikram", "asha", "divya");

        Set<String> yesSet = new HashSet<>(yesterday);
        Set<String> todaySet = new HashSet<>(today);

        List<String> comon = yesterday.stream().filter(todaySet::contains).toList();
        List<String> diff = yesterday.stream().filter(Predicate.not(todaySet::contains)).toList();
        List<String> secondDiff = today.stream().filter(Predicate.not(yesSet::contains)).toList();

        System.out.println(comon);
        System.out.println(diff);
        System.out.println(secondDiff);
    }
}
