package org.example.corejava.streams;

import java.util.Comparator;
import java.util.List;
import java.util.stream.IntStream;
//Check whether a list is sortedin ascendingorder.
public class CheckListInAscOrderOrNot {
    public static void main(String[] args) {
        System.out.println(isSorted(List.of(1, 3, 3, 8, 12), Comparator.naturalOrder()));
        System.out.println(isSorted(List.of(1, 9, 4), Comparator.naturalOrder()));
        System.out.println(isSorted(List.of("kiwi", "fig", "apple"), Comparator.reverseOrder()));
        System.out.println(isSorted(List.<Integer>of(), Comparator.naturalOrder()));
    }

    private static <T> boolean isSorted(List<T> list, Comparator<? super T> tComparator) {
        return IntStream.range(0,list.size()-1)
                .allMatch(i->tComparator.compare(list.get(i), list.get(i+1))<=0);
    }


}
