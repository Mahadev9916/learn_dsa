package org.example.corejava.streams;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class OccuranceOfElement {
    public static void main(String[] args) {
        List<String> list = List.of("mahadev","raj","ram","raj","ram","var","mahadev");

        Map<String, Long> collect = list.stream().collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
        System.out.println(collect);
    }
}
