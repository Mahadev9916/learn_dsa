package org.example.corejava.streams;

import java.util.List;
import java.util.Locale;

public class StringStartsWithPrifix {
    public static void main(String[] args) {
        List<String> cities = List.of("Pune", "Patna", "Mumbai", "pondicherry", "Delhi", "PANAJI");
        String prefix = "p";

        List<String> result = cities.stream().filter(s->s.toLowerCase(Locale.ROOT).startsWith(prefix.toLowerCase(Locale.ROOT))).toList();

        System.out.println(result+"  "+result.size());
    }
}
