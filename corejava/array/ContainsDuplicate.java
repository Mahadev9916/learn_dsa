package org.example.corejava.array;

import java.util.HashSet;
import java.util.Set;

public class ContainsDuplicate {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4};
        System.out.println(containsDuplicate(arr));
        System.out.println(containsDuplicatearr(arr));

    }

    private static boolean containsDuplicatearr(int[] arr) {
        int left=0, right = arr.length-1;
        while(left<right){
            if(arr[left] == arr[right]){
                return true;
            }
            left++;
            right--;
        }
        return false;
    }

    public static boolean containsDuplicate(int[] nums) {
          Set<Integer> set = new HashSet<>();
          for(int num : nums){
              if(set.contains(num)){
                  return true;
              }
              set.add(num);
          }
          return false;
    }
}
