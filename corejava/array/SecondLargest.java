package org.example.corejava.array;

public class SecondLargest {
    public static void main(String[] args) {
        int[] arr = {10, 5, 20, 8, 20};
        System.out.println(secondLargest(arr)); // 10
    }

    private static int secondLargest(int[] arr) {

        Integer first = null;
        Integer second = null;

        for (int i = 0; i < arr.length; i++) {
            int n = arr[i];
            if(first==null || n>first){
                second = first;
                first = n;
            } else if (n<first &&(second==null || n>second)) {
                second = n;
            }
        }
        return second;
    }

}
