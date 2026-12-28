package org.example.corejava.streams;

import java.util.Arrays;
import java.util.List;

public class FlattenList {
    public static void main(String[] args) {
        List<List<Integer>> batches = List.of(List.of(1, 2, 3), List.of(), List.of(4, 5), List.of(6));
        int[][] grid = { {1, 2}, {3, 4, 5}, {6} };

        List<Integer> list = batches.stream().flatMap(List::stream).toList();
        int[] grids = Arrays.stream(grid).flatMapToInt(Arrays::stream).toArray();
    }
}
