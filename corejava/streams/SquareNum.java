package org.example.corejava.streams;

import java.util.Arrays;
import java.util.List;

public class SquareNum {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(2,3,4,9);

        List<Integer> result = list.stream().map(n -> n * n).toList();
        System.out.println(result);

    }
}
