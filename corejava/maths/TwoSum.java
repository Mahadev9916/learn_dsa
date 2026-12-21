package org.example.corejava.maths;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    public static void main(String[] args) {
        int[] arr = {1,3,2,4,1};
        System.out.println(Arrays.toString(twoSumWithoutSorting(arr,6)));
        Arrays.sort(arr);
        System.out.println(Arrays.toString(twoSum(arr, 6)));
    }

    private static int[] twoSumWithoutSorting(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();    // value -> index
        for (int i = 0; i < nums.length; i++) {
            int need = target - nums[i];
            if (seen.containsKey(need)) {
                return new int[]{seen.get(need), i};
            }
            seen.put(nums[i], i);
        }
        return new int[]{};
    }

    public static int[] twoSum(int[] nums, int target) {
        int left = 0, right = nums.length-1;
        while(left<right){
            int sum = nums[left]+nums[right];
            if(sum ==target){
                return new int[]{left,right};
            } else if (sum<target) {
                left++;
            } else {
                right--;
            }
        }
        return new int[]{};
    }
}
