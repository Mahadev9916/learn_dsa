package org.example.corejava.string;

public class StringRotaion {
    public static void main(String[] args) {
        System.out.println(stringRotation("abcd", "dabc"));
        System.out.println(stringRotation("abcd", "cdab"));

    }

    private static boolean stringRotation(String s1, String s2) {
        if(s1.length()!=s2.length()){
            return false;
        }
        //concat s1 itself  abcdabcd contains dabc
        String doubled = s1+s1;
//        if(doubled.contains(s2)){
//            return true;
//        }
        return doubled.contains(s2);
    }
}
