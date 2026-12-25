package org.example.corejava.streams;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class MaxNumber {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(2,3,4,9);
//        int max = list.stream().reduce(0,(a,b)->Math.max(a,b));
        int max = list.stream()
                .reduce((a, b) -> a > b ? a : b)
                .orElseThrow();
        System.out.println(max);


        int m1 = list.stream().reduce(Integer::max).orElseThrow();
        int m2 = list.stream().max(Integer::compare).orElseThrow();
        int m3 = list.stream().mapToInt(Integer::intValue).max().orElseThrow();
        int m4 = Collections.max(list);
    }
}
