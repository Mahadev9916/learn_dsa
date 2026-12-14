package org.example.corejava.string;

public class Palindrome {
    public static void main(String[] args) {
        String str = "radad";
        boolean isPalindrome = checkPalindrome(str);
        System.out.println(str + " is a palindrome: " + isPalindrome);
    }

    public static boolean checkPalindrome(String str) {
        int left = 0;
        int right = str.length() - 1;

        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
