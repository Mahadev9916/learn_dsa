package org.example.corejava.streams;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class SortsByHighestFrequency {
    public static void main(String[] args) {
        int[] arr = {5, 3, 8, 3, 5, 9, 8, 3};

        Map<Integer, Long> freq = Arrays.stream(arr)
                .boxed()
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        LinkedHashMap::new,
                        Collectors.counting()));

        System.out.println(freq); // {5=2, 3=3, 8=2, 9=1}

        List<Map.Entry<Integer, Long>> sorted = freq.entrySet().stream()
                .sorted(Map.Entry.<Integer, Long>comparingByValue(Comparator.reverseOrder())
                        .thenComparing(Map.Entry.comparingByKey()))
                .toList();

        System.out.println(sorted); // [3=3, 5=2, 8=2, 9=1]
    }
}
