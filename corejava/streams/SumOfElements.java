package org.example.corejava.streams;

import java.util.Arrays;
import java.util.List;

public class SumOfElements {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(2,3,4,9);

        int sum = list.stream().reduce(0,(a,b)->a+b);
        int product = list.stream().reduce(1,(a,b)->a*b);

        System.out.println(sum +"   "+product);

    }
}
