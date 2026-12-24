package org.example.corejava.array;

import java.util.Arrays;

public class MissingNumber {
    public static void main(String[] args) {
        int[] arr = {3,0,1};
//        Arrays.sort(arr);
        System.out.println(missingNumber(arr));
    }

    private static int missingNumber(int[] arr) {
//        int maxNum = Arrays.stream(arr).max().getAsInt();
        int maxNum = arr.length;
        int arraySum = Arrays.stream(arr).sum();
        int totalSum = (maxNum)*(maxNum+1)/2;
        return totalSum-arraySum;
    }


    public int missingNumberNum(int[] nums) {
        int n = nums.length;
        int missing = n;
        for (int i = 0; i < n; i++) {
            missing += i - nums[i];      // add expected, subtract actual
        }
        return missing;
    }

    public static class MajorityElementByVoting {
        public static void main(String[] args) {
            int[] nums = {2,2,1,3,2,2};
            System.out.println(majorityElement(nums));
        }

        private static int majorityElement(int[] nums){
            int majority = nums[0];
            int voting = 1;
             for(int i =1;i<nums.length;i++){
                 if(voting==0){
                     voting++;
                     majority = nums[i];
                 } else if(majority==nums[i]){
                     voting++;
                 } else {
                     voting--;
                 }
             }
             return majority;
        }
    }
}
