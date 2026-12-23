package org.example.corejava.string;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class NonRepeatingCharacter {
    public static void main(String[] args) {
        String str = "aabbncdss";
        Map<Character, Integer> map = new LinkedHashMap<>();
        for(char c : str.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
        }

        for(Map.Entry<Character, Integer> entry : map.entrySet()){
            if(entry.getValue()==1){
                System.out.println(entry.getKey());
                break;
            }
        }



        //using streams
        String name = "mahadev";
//        List<Map.Entry<Character, Long>> list =
                name.chars().mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(c -> c, LinkedHashMap::new, Collectors.counting()))
                .entrySet()
                .stream().filter(key -> key.getValue() == 1)
                .forEach(s-> System.out.println(s.getKey()));
    }


    //most easy way
//    for (int i = 0; i < str.length(); i++) {
//        char c = str.charAt(i);
//        if (str.indexOf(c) == str.lastIndexOf(c)) {
//            System.out.println(c);
//            break;
//        }
//    }
}
