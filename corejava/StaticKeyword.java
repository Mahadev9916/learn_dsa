package org.example.corejava;

import java.util.HashMap;
import java.util.Map;

//the static keyword is primarily used for memory management.
// It signifies that a member (variable, method, or inner class) belongs to the class itself rather than to a specific instance (object) of that class.
public class StaticKeyword {
    public static void main(String[] args) {
        System.out.println(byMap("Listen", "Silent"));        // true
    }

    private static boolean byMap(String s1,String s2){
        if(s1.length()!=s2.length()){
            return false;
        }

        Map<Character,Integer> map = new HashMap<>();
        for(char c:s1.toLowerCase().toCharArray()){
            map.merge(c,1,Integer::sum);
        }

        for (char c:s2.toLowerCase().toCharArray()){
            if(!map.containsKey(c)){
                return false;
            }
            map.merge(c,-1,(a,b)-> a+b ==0?null:a+b);

        }
        return map.isEmpty();
    }
}
