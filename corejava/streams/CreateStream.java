package org.example.corejava.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class CreateStream {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Mahadev", "Deevansh","Deepu");
        names.stream();

        String[] arr = {"Mahadev", "Deevansh","Deepu"};
        Arrays.stream(arr);

        Stream.of(1,2,3);
        Stream.generate(Math::random).limit(10);
    }
}
