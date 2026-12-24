package org.example.corejava.array;

import java.util.HashMap;
import java.util.Map;

public class MajorityElement {
    public static void main(String[] args) {
        int[] nums = {2,2,1,3,2,3,3,3,3};
        System.out.println(majorityElement(nums));
    }

     private static int majorityElement(int[] nums){
         Map<Integer, Integer> map = new HashMap<>();
         for(int num: nums){
             map.put(num, map.getOrDefault(num,0)+1);
         }

         int maxValue = Integer.MIN_VALUE;
         int maxKey = 0;
         for(Map.Entry<Integer,Integer> entry : map.entrySet() ){
              if(entry.getValue()>maxValue){
                  maxValue = entry.getValue();
                  maxKey = entry.getKey();
              }
         }
         return maxKey;
     }

     //2nd way sort array and return arr.length/2
//     majority is smallest:   2 2 2 2 9 9 9     middle = 2
//    majority is largest:    1 1 1 2 2 2 2     middle = 2
//    majority in between:    1 2 2 2 2 2 9     middle = 2
}
