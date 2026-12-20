package org.example.corejava.maths;

import java.util.stream.IntStream;

public class PalindromeNumber {
    public static void main(String[] args) {
        int n = 1212;
        System.out.println("is number is palindrome "+isPalindrome(n));
        int rem = 0, orginal = n;
        while(n>0){
            rem = n % 10 + rem*10;
            n/= 10;
        }
        System.out.println(orginal == rem);
    }

    private static boolean isPalindrome(int n) {
        String value = String.valueOf(n);
        return IntStream.rangeClosed(0, value.length()/2)
                .allMatch(i-> value.charAt(i)==value.charAt(value.length()-1-i));
    }
}
