package org.example.corejava.streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class SortDescOrder {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(2,3,4,9);
        List<Integer> result = list.stream().sorted(Comparator.reverseOrder()).toList();
        System.out.println(result);
    }
}
