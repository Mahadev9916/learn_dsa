package org.example.corejava.array;

import java.util.Arrays;

public class SquaresSortedArray {
    public static void main(String[] args) {
        int[] arr = {-4,-1,0,3,10};
//        int[] array = Arrays.stream(arr).map(i -> i * i).toArray(); nlogn
//        Arrays.sort(array);
//        System.out.println(Arrays.toString(array));


        int[] result = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = arr[i]*arr[i];
        }

        int left=0, right = arr.length-1;
        for (int i = arr.length-1; i >=0; i--) {
            if(arr[left]>arr[right]){
                result[i] = arr[left];
                left++;
            } else {
                result[i] = arr[right];
               right--;
            }
        }

        System.out.println(Arrays.toString(result));
    }
}
