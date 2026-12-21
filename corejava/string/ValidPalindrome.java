package org.example.corejava.string;

public class ValidPalindrome {
    public static void main(String[] args) {
        String str = "A man, a plan, a canal: Panama";
        str = str.replaceAll("[^a-zA-Z0-9]","").toLowerCase();
        System.out.println(checkPalindome(str));
    }

    private static boolean checkPalindome(String str) {
        int left =0, right = str.length()-1;
        while(left<right){
            while (left < right && !Character.isLetterOrDigit(str.charAt(left))) left++;
            while (left < right && !Character.isLetterOrDigit(str.charAt(right))) right--;
            if(str.charAt(left)!= str.charAt(right)){
               return false;
            }
            left++;
            right--;
        }
        return true;
    }


}
