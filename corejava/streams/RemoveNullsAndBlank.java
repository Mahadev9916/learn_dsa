package org.example.corejava.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class RemoveNullsAndBlank {
    public static void main(String[] args) {
        List<String> raw = Arrays.asList(" pune ", null, "", " ", "mumbai", null, " delhi");

        List<String> result = raw.stream()
                .filter(Objects::nonNull)
                .map(String::strip)  //removes leading and trailing whitespace from each string
                .filter(s -> !s.isBlank()).toList();
        System.out.println(result);
    }
}
