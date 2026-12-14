package org.example.corejava.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ReverseWords {
    public static void main(String[] args) {
        String sentence = "I love Java";
        String[] str = sentence.split(" ");
        String result  = Arrays.stream(str).map(word->new StringBuilder(word).reverse().toString())
                .collect(Collectors.joining(" "));
        System.out.println(result);
    }
}
