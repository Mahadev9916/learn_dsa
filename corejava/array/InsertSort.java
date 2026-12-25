package org.example.corejava.array;

import java.util.Arrays;
//revise
public class InsertSort {
    public static void main(String[] args) {
        int[] a = {5, 3, 8, 1};
        insertSort(a);
        System.out.println(Arrays.toString(a));
    }

    private static void insertSort(int[] a) {
        for (int i = 1; i < a.length; i++) {
            int key = a[i];
            int j = i-1;
             while(j>=0 && a[j]>key){
                 a[j+1] = a[j];
                 j=j-1;
             }
             a[j+1]=key;
        }
    }
}
