package org.example.string;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class StringReverse {

    public static void main(String[] args) {
        String str="mahadev";
        String str1="";

        // 1st way: Prepending each character to result string
        for (int i = 0; i < str.length(); i++) {
            str1 = str.charAt(i) + str1; // O(n^2) time due to string immutability; O(n) space
        }
// ⚠️ Each `+` creates a new string → costly in time as size grows

// 2nd way: Appending from last character to start
        for (int i = str.length() - 1; i >= 0; i--) {
            str1 = str1 + str.charAt(i); // O(n^2) time; O(n) space
        }
// ⚠️ Similar to above, repeated appends on immutable strings hurt performance

// 3rd way: Using StringBuilder and indexing in reverse
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = str.toCharArray().length - 1; i >= 0; i--) {
            stringBuilder.append(str.toCharArray()[i]); // O(n) time; O(n) space
        }
// ✅ Efficient append; avoids string immutability overhead

// 4th way: Using stack (Deque) and popping characters
        Deque<Character> deque = new ArrayDeque<>();
        for (char c : str.toCharArray()) {
            deque.push(c); // O(n) time & space
        }
        StringBuilder reverse = new StringBuilder();
        while (!deque.isEmpty()) {
            reverse.append(deque.pop()); // O(n) time
        }
// ✅ Clear logic using stack behavior (LIFO)

// 5th way: Using Java Streams and mapping reversed chars
        String str3 = IntStream.rangeClosed(1, str.length())
                .mapToObj(i -> str.charAt(str.length() - i)) // O(n)
                .map(String::valueOf)
                .collect(Collectors.joining()); // O(n) time; O(n) space
// ✅ Functional approach, though streams add slight overhead internally


    }
}
