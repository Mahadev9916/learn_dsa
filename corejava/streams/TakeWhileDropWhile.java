package org.example.corejava.streams;

import java.util.List;

public class TakeWhileDropWhile {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(2, 4, 6, 7, 8, 10);

        numbers.stream().filter(n -> n % 2 == 0).toList();    // [2, 4, 6, 8, 10]
        numbers.stream().takeWhile(n -> n % 2 == 0).toList(); // [2, 4, 6]
        numbers.stream().dropWhile(n -> n % 2 == 0).toList(); // [7, 8, 10]
    }
}


//filter keeps every match, wherever it is.
//takeWhile keeps elements until the first failure (7), then stops. The later 8 and 10 are ignored.
//dropWhile discards elements until the first failure (7), then keeps everything from there, including the even numbers.