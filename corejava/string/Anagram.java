package org.example.corejava.string;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.*;
import java.util.function.Function;
import java.util.stream.*;

public class Anagram {

    // 1. Sorting: O(n log n)
    static boolean bySorting(String a, String b) {
        char[] x = a.toLowerCase().toCharArray();
        char[] y = b.toLowerCase().toCharArray();
        Arrays.sort(x);
        Arrays.sort(y);
        return Arrays.equals(x, y);
    }

    // 2. HashMap: O(n)
    static boolean byMap(String a, String b) {
        String x = a.toLowerCase();
        String y = b.toLowerCase();
        if (x.length() != y.length()) return false;

        Map<Character, Integer> count = new HashMap<>();
        for (char c : x.toCharArray()) {
            count.merge(c, 1, Integer::sum);
        }
        for (char c : y.toCharArray()) {
            if (!count.containsKey(c)) return false;
            // returning null removes the entry
            count.merge(c, -1, (old, d) -> old + d == 0 ? null : old + d);
        }
        return count.isEmpty();
    }

    // 3. Count array: O(n), only for letters a-z
    static boolean byArray(String a, String b) {
        String x = a.toLowerCase();
        String y = b.toLowerCase();
        if (x.length() != y.length()) return false;

        int[] count = new int[26];
        for (int i = 0; i < x.length(); i++) {
            count[x.charAt(i) - 'a']++;
            count[y.charAt(i) - 'a']--;
        }
        return Arrays.stream(count).allMatch(n -> n == 0);
    }

    // 4. Java 8 stream sorting: O(n log n)
    static boolean byStreamSort(String a, String b) {
        return sortedKey(a).equals(sortedKey(b));
    }

    static String sortedKey(String s) {
        return s.toLowerCase().chars()
                .sorted()
                .mapToObj(c -> String.valueOf((char) c))
                .collect(Collectors.joining());
    }

    // 5. Java 8 groupingBy: O(n)
    static boolean byGrouping(String a, String b) {
        return frequency(a).equals(frequency(b));
    }

    static Map<Integer, Long> frequency(String s) {
        return s.toLowerCase().chars()
                .boxed()
                .collect(Collectors.groupingBy(
                        Function.identity(), Collectors.counting()));
    }

    public static void main(String[] args) {
        System.out.println(bySorting("Listen", "Silent"));    // true
        System.out.println(byMap("Listen", "Silent"));        // true
        System.out.println(byArray("Listen", "Silent"));      // true
        System.out.println(byStreamSort("Listen", "Silent")); // true
        System.out.println(byGrouping("Listen", "Silent"));   // true
    }
}
