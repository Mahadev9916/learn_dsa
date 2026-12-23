package org.example.corejava.string;

public class DuplicateCharinString {
    public static void main(String[] args) {
        String str = "aabbb";
        int[] count = new int[Character.MAX_VALUE+1];

        for(char c: str.toCharArray()){
            count[c]++;
        }

        for(char c : str.toCharArray()){
            if(count[c]>1){
                System.out.println(c+"  "+count[c]);
                count[c] = 0;          // so the same char isn't printed again
            }
        }
    }
}
