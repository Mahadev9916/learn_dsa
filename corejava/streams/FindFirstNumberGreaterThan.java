package org.example.corejava.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class FindFirstNumberGreaterThan {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(2,3,40,9,10);
        Optional<Integer> num = list.stream().filter(n->n>10).findFirst();
        System.out.println(num.get());

    }
}
