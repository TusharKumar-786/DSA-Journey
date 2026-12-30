package Kunal_Youtube.LeetCode_Problems;

import java.util.Arrays;

public class Missing_Number268 {
    static  int missingNumber(int[] nums) {
        int i = 0;
        while(i < nums.length){
            int correctIdx = nums[i];
            if(nums[i]< nums.length && nums[i] != nums[correctIdx]){
                int temp = nums[i];
                nums[i] = nums[correctIdx];
                nums[correctIdx] = temp;
            }
            else{
                i++;
            }
        }
        for(i=0; i<nums.length; i++){
            if(nums[i] != i){
                return i;
            }
        }
        return  nums.length;
    }

    public static void main(String[] args) {
        int[] nums = {9,6,4,2,3,5,7,0,1};

        System.out.println(missingNumber(nums));


    }
}
