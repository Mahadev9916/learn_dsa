package org.example.corejava.array;

import java.util.*;

public class NumbersDisappearedInArray {
    public static void main(String[] args) {
        int[] arr = {4,3,2,7,8,2,3,1};
        System.out.println(findDisappearedNumbers(arr));
    }

    private static List<Integer> findDisappearedNumbers(int[] arr) {
       Set<Integer> set = new TreeSet<>();
        for(int num : arr){
            set.add(num);
        }

        List<Integer> list = new ArrayList<>();
        for (int i = 1; i <= arr.length; i++) {
            if(!set.contains(i)){
                list.add(i);
            }
        }
        return list;
    }
}
