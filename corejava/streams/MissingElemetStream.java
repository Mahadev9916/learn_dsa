package org.example.corejava.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class MissingElemetStream {
    public static void main(String[] args) {
        int[] num = {1,2,2,4,5,5,7,5,8,9};

        Set<Integer> set = Arrays.stream(num).boxed().collect(Collectors.toSet());

        List<Integer> result = IntStream.rangeClosed(1, 9).filter(n -> !set.contains(n)).boxed().toList();
        System.out.println(result);
    }
}
