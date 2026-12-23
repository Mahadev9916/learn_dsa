package org.example.corejava.string;

public class ReverseEachWord {
    public static void main(String[] args) {
        String str = "How are you";
        String[] newStr = str.strip().split("\\s+");
        StringBuilder result = new StringBuilder();
        for(String word : newStr){
            char[] chars = word.toCharArray();
            reverseArray(chars);
            if (result.length() > 0) {
                result.append(' ');          // space between words only
            }
            result.append(chars);
        }
        System.out.println(result);
    }

    private static void reverseArray(char[] chars) {
        int left = 0, right = chars.length-1;
        while (left<right){
            char temp = chars[left];
            chars[left] = chars[right];
            chars[right] = temp;
            left++;
            right--;
        }
    }
}
