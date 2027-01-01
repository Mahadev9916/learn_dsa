package org.example.corejava.streams;

import java.util.Locale;
import java.util.stream.Collectors;

public class SortStringChar {
    public static void main(String[] args) {
        String str = "mahadev";

        String collect = str.toLowerCase().chars().sorted().mapToObj(c -> String.valueOf((char) c)).collect(Collectors.joining());
        System.out.println(collect);
    }
}
